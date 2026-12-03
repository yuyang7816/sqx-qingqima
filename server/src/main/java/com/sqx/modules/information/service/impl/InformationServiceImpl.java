package com.sqx.modules.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.information.dao.ArticleBrowsingHistoryDao;
import com.sqx.modules.information.dao.InformationDao;
import com.sqx.modules.information.dao.SignUpDao;
import com.sqx.modules.information.entity.ArticleBrowsingHistory;
import com.sqx.modules.information.entity.Information;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.information.service.InformationService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.utils.SenInfoCheckUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.*;

/**
 *
 */
@Service
public class InformationServiceImpl extends ServiceImpl<InformationDao, Information> implements InformationService {

    @Autowired
    private ArticleBrowsingHistoryDao articleBrowsingHistoryDao;
    @Autowired
    private SignUpDao signUpDao;
    @Autowired
    private UserService userService;
    @Autowired
    private MessageService messageService;

    /**
     * 创建线程池处理业务逻辑
     */
    private ThreadFactory namedThreadFactory = new ThreadFactoryBuilder().build();
    private ExecutorService singleThreadPool = new ThreadPoolExecutor(30, 100,
            0L, TimeUnit.MILLISECONDS,
            new LinkedBlockingQueue<>(1024), namedThreadFactory, new ThreadPoolExecutor.AbortPolicy());


    @Override
    public Result insertInformation(Information information){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        information.setCreateTime(sdf.format(new Date()));
        information.setContactNum(0);
        if(information.getId()!=null){
            baseMapper.updateById(information);
        }else{
            baseMapper.insert(information);
            singleThreadPool.submit(new Runnable() {
                @Override
                public void run() {
                    //给所有商家推送消息
                    List<UserEntity> list = userService.list(new QueryWrapper<UserEntity>().eq("status", 1));
                    for (UserEntity user : list) {
                        MessageInfo messageInfo=new MessageInfo();
                        messageInfo.setTitle("新活动通知");
                        messageInfo.setContent(information.getName());
                        messageInfo.setState(String.valueOf(5));
                        messageInfo.setUserName(user.getUserName());
                        messageInfo.setUserId(String.valueOf(user.getUserId()));
                        messageInfo.setCreateAt(DateUtils.format(new Date()));
                        messageInfo.setIsSee("0");
                        messageService.saveBody(messageInfo);
                    }
                }
            });
        }
        return Result.success();
    }



    @Override
    public Result deleteInformationById(String ids){
        for(String id:ids.split(",")){
            baseMapper.deleteById(Long.parseLong(id));
        }
        return Result.success();
    }

    @Override
    public Result updateInformation(Information information){
        baseMapper.updateById(information);
        return Result.success();
    }

    @Override
    public Result selectInformationList(Integer page, Integer limit, String phone, Long classifyId, String search, Long userId, Integer status,String province,String city,String district){
        Page<Information> pages=new Page<>(page,limit);
        return Result.success().put("data",baseMapper.selectInformationList(pages,phone,classifyId,search,userId,status,province,city,district));
    }

    @Override
    public Result selectInformationListByHistory(Integer page, Integer limit, Long userId){
        Page<Information> pages=new Page<>(page,limit);
        return Result.success().put("data",baseMapper.selectInformationListByHistory(pages,userId));
    }

    @Override
    public Result updateInformationStatus(Long id){
        Information information = baseMapper.selectById(id);
        if(information.getStatus().equals(1)){
            information.setStatus(2);
            signUpDao.updateStatusByInformationId(information.getId());
        }else{
            information.setStatus(1);
        }
        baseMapper.updateById(information);
        return Result.success();
    }

    @Override
    public Result updateInformationActivityStatus(Long id,Integer status){
        Information information = baseMapper.selectById(id);
        information.setActiveState(status);
        baseMapper.updateById(information);
        if(status==3){
            signUpDao.updateStatusByInformationId(information.getId());
        }
        return Result.success();
    }


    @Override
    public Result auditInformation(String ids, String content, Integer status){
        for(String id:ids.split(",")){
            Information information = baseMapper.selectById(Long.parseLong(id));
            if(information!=null && information.getStatus().equals(0)){
                if(status==1){
                    information.setStatus(1);
                    information.setContent(content);
                }else{
                    information.setStatus(3);
                    information.setContent(content);
                }
                baseMapper.updateById(information);
            }
        }
        return Result.success();
    }



    @Override
    public Result selectInformationDetails(Long id, String longitude, String latitude, Long userId){
        baseMapper.updateInformationPageView(id);
        if(userId!=null){
            ArticleBrowsingHistory articleBrowsingHistory1 = articleBrowsingHistoryDao.selectCount(id, userId);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            if(articleBrowsingHistory1!=null){
                articleBrowsingHistory1.setCreateTime(sdf.format(new Date()));
                articleBrowsingHistoryDao.updateById(articleBrowsingHistory1);
            }else{
                ArticleBrowsingHistory articleBrowsingHistory=new ArticleBrowsingHistory();
                articleBrowsingHistory.setArticleId(id);
                articleBrowsingHistory.setUserId(userId);
                articleBrowsingHistory.setCreateTime(sdf.format(new Date()));
                articleBrowsingHistoryDao.insert(articleBrowsingHistory);
            }
        }
        Information information = baseMapper.selectInformationById(id,userId);
        SignUp signUp = signUpDao.selectByUserId(userId, id);
        if(signUp!=null){
            information.setSignUpStatus(2);
        }else{
            information.setSignUpStatus(1);
        }
        return Result.success().put("data",information);
    }

    @Override
    public Result updateInformationContactNum(Long id) {
        baseMapper.updateInformationContactNum(id);
        return Result.success();
    }

    @Override
    public Result updateInformationActiveState(Long id) {
        Information information = baseMapper.selectById(id);

        if(information.getActiveState().equals(0)){
            information.setActiveState(1);
        }else{
            information.setActiveState(0);
        }
        baseMapper.updateById(information);
        return Result.success();
    }


}
