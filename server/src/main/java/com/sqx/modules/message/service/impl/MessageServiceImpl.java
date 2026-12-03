package com.sqx.modules.message.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Query;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.message.dao.MessageInfoDao;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 消息
 */
@Service
public class MessageServiceImpl extends
        ServiceImpl<MessageInfoDao, MessageInfo> implements MessageService {

    @Autowired
    private MessageInfoDao messageInfoDao;
    @Autowired
    private UserService userService;

    @Override
    public Result auditMessage(Long messageId,Integer status,String auditContent){
        MessageInfo messageInfo = baseMapper.selectById(messageId);
        messageInfo.setStatus(status);
        UserEntity byId = userService.getById(messageInfo.getByUserId());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if(status==2){
            if(byId.getStatus().equals(1)){

                //2封号
                byId.setStatus(2);
                userService.updateById(byId);
                MessageInfo messageInfos = new MessageInfo();
                messageInfos.setContent("当前账号存在违规行为，已被系统封禁，如有疑问，请联系客服！");
                messageInfos.setTitle("账号封禁通知");
                messageInfos.setState(String.valueOf(5));
                messageInfos.setUserName(byId.getUserName());
                messageInfos.setUserId(String.valueOf(byId.getUserId()));
                messageInfos.setCreateAt(sdf.format(new Date()));
                messageInfos.setIsSee("0");
                baseMapper.insert(messageInfos);
            }

        }
        messageInfo.setAuditContent(auditContent);
        baseMapper.updateById(messageInfo);
        return Result.success();
    }


    @Override
    public PageUtils selectMessageList(Map<String,Object> params){
        Long userId = (Long)params.get("userId");
        Integer state = (Integer)params.get("state");
        Object type = params.get("type");
        Integer platform = (Integer)params.get("platform");
        Integer status = (Integer)params.get("status");
        Object tearoomId = params.get("tearoomId");
        Object userName = params.get("userName");
        Object phone = params.get("phone");
        Object content = params.get("content");
        Object title = params.get("title");

        IPage<MessageInfo> page = this.page(
                new Query<MessageInfo>().getPage(params),
                new QueryWrapper<MessageInfo>()
                        .eq(userId!=null,"user_id", userId)
                        .eq(state!=null,"state", state)
                        .and(state==null,Wrapper -> Wrapper.eq("state", "4").or().eq("state ","5"))
                        .eq(type!=null && !"".equals(type),"type", type)
                        .eq(status!=null,"status", status)
                        .eq(tearoomId!=null,"platform_id", tearoomId)
                        .like(userName!=null,"user_name", userName)
                        .like(phone!=null,"phone", phone)
                        .like(content!=null,"content", content)
                        .like(title!=null,"title", title)
                        .eq(platform!=null,"platform", platform).orderByDesc("create_at")
        );
        List<MessageInfo> records = page.getRecords();
        if(records.size()>0){
            for(MessageInfo messageInfo:records){
                if(messageInfo.getUserId()!=null){
                    UserEntity user = userService.getById(messageInfo.getUserId());
                    if(user!=null){
                        messageInfo.setUserName(user.getUserName());
                    }
                    messageInfo.setUserEntity(user);
                }
                if(messageInfo.getByUserId()!=null){
                    UserEntity user = userService.getById(messageInfo.getByUserId());
                    if(user!=null){
                        messageInfo.setByUserName(user.getUserName());
                    }
                }
                if(messageInfo.getState().equals("4")){
                    if(messageInfo.getPlatform()!=null){
                        messageInfo.setMessageInfo(baseMapper.selectById(messageInfo.getPlatform().longValue()));
                    }
                }
            }
        }

        return new PageUtils(page);
    }

    @Override
    public int saveBody(MessageInfo messageInfo){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date now = new Date();
        messageInfo.setStatus(0);
        messageInfo.setCreateAt(sdf.format(now));
        /*if("3".equals(messageInfo.getState())){
            UserEntity userEntity = userService.selectUserById(Long.parseLong(messageInfo.getUserId()));
            userEntity.setStatus(2);
            userService.updateById(userEntity);
        }*/
        return messageInfoDao.insert(messageInfo);
    }

    @Override
    public int update(MessageInfo messageInfo){
        return messageInfoDao.updateById(messageInfo);
    }

    @Override
    public int delete(Long id){
        return messageInfoDao.deleteById(id);
    }

    @Override
    public MessageInfo selectMessageById(Long id){
        return messageInfoDao.selectById(id);
    }

    @Override
    public int updateSendState(Long userId, Integer state) {
        return messageInfoDao.updateSendState(userId, state);
    }

    @Override
    public Result selectActivitySignList(Integer page,Integer limit,Long activityId,String activityName,String userName,String phone){
        IPage<MessageInfo> messageInfoIPage = messageInfoDao.selectPage(new Page<>(page, limit),
                new QueryWrapper<MessageInfo>()
                        .eq("state",110)
                        .eq(activityId!=null,"platform_id",activityId)
                        .like(userName!=null,"user_name",userName)
                        .like(phone!=null,"phone",phone)
                        .like(StringUtils.isNotEmpty(activityName),"content",activityName)
                        .orderByDesc("create_at"));
        return Result.success().put("data",messageInfoIPage);
    }

}
