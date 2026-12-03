package com.sqx.modules.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserCertificationDao;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.entity.UserCertification;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserCertificationService;
import com.sqx.modules.app.utils.VerifyIdCardUtils;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

@Service
@AllArgsConstructor
public class UserCertificationImpl extends ServiceImpl<UserCertificationDao, UserCertification> implements UserCertificationService {

    private UserDao userDao;
    private CommonInfoService commonInfoService;
    private MessageService messageService;

    @Override
    public Result insert(UserCertification userCertifications) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //查询身份证是否被绑定
        UserCertification userCertification = baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("id_number", userCertifications.getIdNumber()).eq("status", 1));
        if (userCertification != null) {
            return Result.error("身份证号已经被绑定");
        } else {
            boolean flag=false;
            String value = commonInfoService.findOne(260).getValue();
            if("是".equals(value)){
                //判断身份证是否合法
                String result = VerifyIdCardUtils.verifyIdCard(userCertifications.getIdNumber(), userCertifications.getName());
                if("ok".equals(result)){
                    flag=true;
                }else{
                    return Result.error("您填写的信息有误，请检查后重试！");
                }
            }

            //查询是否实名过
            UserCertification userCertification1 = baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userCertifications.getUserId()));
            if (userCertification1 == null) {
                //没有实名过
                userCertifications.setCreateTime(simpleDateFormat.format(new Date()));
                if(flag){
                    userCertifications.setStatus((long) 1);
                    Integer age = getAgeByCertId(userCertifications.getIdNumber());
                    UserEntity userEntity = userDao.selectById(userCertifications.getUserId());
                    userEntity.setAge(age);
                    String birthDate = userCertifications.getIdNumber().substring(6, 14);
                    userEntity.setBirthday(birthDate.substring(4, 6) + "-" + birthDate.substring(6));
                    userDao.updateById(userEntity);
                }else{
                    userCertifications.setStatus((long) 0);
                }
                userCertifications.setUpdateTime(simpleDateFormat.format(new Date()));
                baseMapper.insert(userCertifications);

            } else {
                //实名过
                userCertification1.setName(userCertifications.getName());
                userCertification1.setIdNumber(userCertifications.getIdNumber());
                userCertification1.setFront(userCertifications.getFront());
                userCertification1.setBack(userCertifications.getBack());
                if(flag){
                    userCertification1.setStatus((long) 1);
                    Integer age = getAgeByCertId(userCertification1.getIdNumber());
                    UserEntity userEntity = userDao.selectById(userCertification1.getUserId());
                    userEntity.setAge(age);
                    String birthDate = userCertification1.getIdNumber().substring(6, 14);
                    userEntity.setBirthday(birthDate.substring(4, 6) + "-" + birthDate.substring(6));
                    userDao.updateById(userEntity);
                }else{
                    userCertification1.setStatus((long) 0);
                }
                userCertification1.setUpdateTime(simpleDateFormat.format(new Date()));
                baseMapper.update(userCertification1, new QueryWrapper<UserCertification>().eq("user_id", userCertifications.getUserId()));

            }
            return Result.success();
        }
    }

    @Override
    public Result isInsert(Long userId) {
        //UserCertification userCertification = baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userId).eq("status", 1));
        UserEntity userEntity = userDao.selectById(userId);
        if (userEntity.getIsAuthentication() != null && userEntity.getIsAuthentication()==1) {
            return Result.success();
        } else {
            return Result.error();
        }
    }

    public static Integer getAgeByCertId(String certId) {
        String birthday = "";
        if (certId.length() == 18) {
            birthday = certId.substring(6, 10) + "/"
                    + certId.substring(10, 12) + "/"
                    + certId.substring(12, 14);
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        Date now = new Date();
        Date birth = new Date();
        try {
            birth = sdf.parse(birthday);
        } catch (ParseException e) {
        }
        long intervalMilli = now.getTime() - birth.getTime();
        int age = (int) (intervalMilli/(24 * 60 * 60 * 1000))/365;
        return age;
    }




    @Override
    public Result queryCertification(Long page, Long limit, String status, String name,String userName,String phone) {
        Page<UserCertification> iPage = new Page(page, limit);
        IPage<UserCertification> iPage1 = baseMapper.queryCertification(iPage, status, name,userName,phone);
        List<UserCertification> userCertifications = iPage1.getRecords();
        for (UserCertification userCertification : userCertifications) {
            if (userCertification != null) {
                //关联用户
                userCertification.setUserEntity(userDao.selectById(userCertification.getUserId()));
            }
        }
        return Result.success().put("data", new PageUtils(iPage1));
    }

    @Override
    public Result queryUserCertification(IPage iPage, String name,String phone) {
        String nname = null;
        if (name != null && !(name.equals(""))) {
            nname = "%" + name + "%";
        }
        String nphone=null;
        if(phone != null && !(phone.equals(""))){
            nphone = "%" + phone + "%";
        }

        return Result.success().put("data", baseMapper.queryUserCertification(iPage, nname,nphone));
    }

    @Override
    public Result auditorUserCertification(Long status, Long userId, String remek) {
        UserCertification userCertification = baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userId));
        MessageInfo messageInfo=new MessageInfo();
        if (userCertification != null) {
            if(status==1){
                UserEntity user=new UserEntity();
                user.setUserId(userId);
                user.setIsAuthentication(1);
                userDao.updateById(user);
                messageInfo.setContent("您的认证通过了！");
            }else{
                messageInfo.setContent("您的认证未通过，请修改后重新提交！");
            }
            userCertification.setStatus(status);
            userCertification.setRemek(remek);
            baseMapper.update(userCertification, new QueryWrapper<UserCertification>().eq("user_id", userId));

            messageInfo.setTitle("认证提醒");
            messageInfo.setUserId(String.valueOf(userCertification.getUserId()));
            messageInfo.setState("5");
            UserEntity userEntity = userDao.selectById(userCertification.getUserId());
            messageInfo.setUserName(userEntity.getUserName());
            messageInfo.setIsSee("0");
            messageService.saveBody(messageInfo);
            String birthDate = userCertification.getIdNumber().substring(6, 14);
            userEntity.setBirthday(birthDate.substring(4, 6) + "-" + birthDate.substring(6));
            userDao.updateById(userEntity);
            return Result.success();
        } else {
            return Result.error("要审核的信息不存在！");
        }

    }



    @Override
    public Result queryInsert(Long userId) {
        return Result.success().put("data", baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userId)));
    }


}
