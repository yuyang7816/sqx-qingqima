package com.sqx.modules.information.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.information.dao.InformationDao;
import com.sqx.modules.information.dao.SignUpDao;
import com.sqx.modules.information.entity.Information;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.information.service.SignUpService;
import com.sqx.modules.information.vo.SignVo;
import com.sqx.modules.integral.dao.UserIntegralDao;
import com.sqx.modules.integral.dao.UserIntegralDetailsDao;
import com.sqx.modules.integral.entity.UserIntegral;
import com.sqx.modules.integral.entity.UserIntegralDetails;
import com.sqx.modules.utils.excel.ExcelData;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Service
public class SignUpServiceImpl extends ServiceImpl<SignUpDao, SignUp> implements SignUpService {
    @Autowired
    private InformationDao informationDao;
    @Autowired
    private SignUpDao signUpDao;
    @Autowired
    private UserIntegralDao userIntegralDao;
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private UserIntegralDetailsDao userIntegralDetailsDao;
    private ReentrantReadWriteLock reentrantReadWriteLock=new ReentrantReadWriteLock(true);


    @Override
    public Result insertSign(SignUp signUp) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            SignUp signUp2 = signUpDao.selectByUserId(signUp.getUserId(), signUp.getInformationId());
            if (signUp2 != null && signUp2.getStatus()==1) {
                return Result.error("你已报名请不要重复点击");
            }
            Information information = informationDao.selectById(signUp.getInformationId());
            if(information.getActiveState().equals(-1)){
                return Result.error("活动还未开始报名，请耐心等待！");
            }else if(information.getActiveState().equals(0)){
                return Result.error("活动还未开始报名，请耐心等待！");
            }else if(information.getActiveState().equals(2)){
                return Result.error("活动已经开始了，不允许在报名！");
            }else if(information.getActiveState().equals(3)){
                return Result.error("活动已经结束了！");
            }
            if(information.getStatus().equals(2)){
                return Result.error("活动已经下架了！");
            }

            if(signUp2 != null && signUp2.getStatus()==3){
                signUp2.setStatus(1);
                baseMapper.updateById(signUp2);
                return Result.success();
            }
            signUp.setStatus(1);
            signUp.setIntegralStatus(1);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = df.format(new Date());
            signUp.setCreateTime(date);
            baseMapper.insert(signUp);
            return Result.success();
        }catch (Exception e){
            e.printStackTrace();
            log.error("车友圈报名出错了！！！"+e.getMessage());
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @SneakyThrows
    @Override
    public Result updateSignStatus(Long id) {
        SignUp signUp = signUpDao.selectById(id);
        if (signUp != null) {
            if(!signUp.getStatus().equals(2)) {
                Information information = informationDao.selectById(signUp.getInformationId());
                if (information.getActiveState().equals(3)) {
                    return Result.error("报名正在进行中不可以取消报名");
                }else if (information.getActiveState().equals(4)) {
                    return Result.error("报名已经结束了不可以取消报名");
                } else {
                    signUp.setStatus(2);
                    signUpDao.updateById(signUp);
                    return Result.success();
                }
            }else{
                return Result.error("你已经取消报名了！");
            }
        } else {
            return Result.error("你还未报名，请先报名");
        }
    }

    @Override
    public Result selectSignList(Integer page, Integer limit, String nickName, String phone,Long userId,Integer status,Long informationId,
                                 Integer integralStatus,String startTime,String endTime) {
        Page<Map<String,Object>> pages = new Page<>(page, limit);
        return Result.success().put("data", new PageUtils(baseMapper.selectSignList(pages, nickName, phone,userId,status,informationId,
                integralStatus,startTime,endTime)));
    }

    @Override
    public ExcelData excelSignList(String nickName, String phone,Long userId,Integer status,Long informationId,Integer integralStatus,
                                   String startTime,String endTime){
        Page<Map<String,Object>> pages = new Page<>(1, -1);
        IPage<Map<String, Object>> mapIPage = baseMapper.selectSignList(pages, nickName, phone, userId, status, informationId,
                integralStatus,startTime,endTime);
        ExcelData data = new ExcelData();
        data.setName("报名列表");
        List<String> titles = new ArrayList();
        titles.add("编号");titles.add("报名用户");titles.add("用户手机号");titles.add("活动名称");
        titles.add("状态");titles.add("创建时间");
        data.setTitles(titles);
        List<List<Object>> rows = new ArrayList();
        for(Map<String, Object> map:mapIPage.getRecords()){
            List<Object> row = new ArrayList();
            row.add(map.get("id"));
            row.add(map.get("userName"));
            row.add(map.get("phone"));
            row.add(map.get("name"));

            String status1 = String.valueOf(map.get("status"));
            if("1".equals(status1)){
                row.add("已报名");
            }else if("2".equals(status1)){
                row.add("已取消");
            }else if("3".equals(status1)){
                row.add("已完成");
            }else{
                row.add("未知");
            }
            row.add(map.get("createTime"));
            rows.add(row);
        }
        data.setRows(rows);
        return data;
    }

    @Override
    public Result deleteInformationById(String ids) {
        String[] split = ids.split(",");
        Integer s = signUpDao.deleteInformationById(split);
        return Result.success();
    }

    @Override
    public Result updateSign(SignUp signUp) {
        baseMapper.updateById(signUp);
        return Result.success();
    }

    @Override
    public Result selectSignById(Long id) {
        SignVo signVo = signUpDao.selectSignById(id);
        return Result.success().put("data", signVo);
    }




}







