package com.sqx.modules.information.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("sign_up")
public class SignUp implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 报名id
     */

    private Long id;

    /**
     * 活动id
     */

    private Long informationId;

    /**
     * 报名人id
     */

    private Long userId;

    /**
     * 创建时间
     */

    private String createTime;

    /**
     * 报名状态 1报名中 2已取消 3已完成
     */

    private Integer status;
    /**
     * 积分
     */
    private Integer integral;

    /**
     *积分状态
     */
    private Integer integralStatus;

    /**
     * 是否推送过消息 1是
     */
    private Integer isSendMsg;

    private String userName;

    private String phone;


}
