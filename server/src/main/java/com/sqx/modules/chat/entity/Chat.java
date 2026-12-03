package com.sqx.modules.chat.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.sqx.modules.app.entity.UserEntity;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("chat")
public class Chat implements Serializable {

    /**
     *聊天记录id
     */
    @TableId(type = IdType.INPUT)
    private Long chatId;

    /**
     *
     */
    private String userKey;

    private String model;

    /**
     * 问题
     */
    @TableField(condition = SqlCondition.LIKE)
    private String prompt;

    /**
     * 百度识别 音频转文字
     */
    private String audioContent;

    /**
     * 答案
     */
    @TableField(condition = SqlCondition.LIKE)
    private String answer;

    /**
     * 用户消息 1文字 2语音
     */
    private String userMessageType;
    
    private Integer messageType;
    @TableField(condition = SqlCondition.LIKE)
    private String nickName;

    /**
     * 用户id
     */
    private Long userId;

    private String wordUrl;

    private String pdfUrl;

    private String musicUrl;

    private String text;

    private String jpgUrl;

    private Integer good;

    private Integer sort;

    /**
     * 用户端删除 1删除 
     */
    private Integer isDelete;

    private Integer sec;

    private Integer free;


    @TableField(exist = false)
    private UserEntity userEntity;

    private String createTime;

}