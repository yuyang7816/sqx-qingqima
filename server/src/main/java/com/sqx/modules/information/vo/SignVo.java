package com.sqx.modules.information.vo;

import java.util.Date;

public class SignVo {
    /**
     * 报名主键
     */
    private Long id;

    /**
     * 报名的创建时间
     */

    private Date createTime;

    /**
     * 报名的状态
     */

    private Integer status;

    /**
     * 活动的描述
     */

    private String remark;

    /**
     * 活动名称
     */

    private String name;

    /**
     * 报名人的名称（用户名称）
     */

    private String username;

    /**
     * 报名人的名称（用户名称）
     */

    private String nickName;

    /**
     * 报名人的头像（用户头像）
     */

    private String imageUrl;

    /**
     * 报名人的手机号（用户手机号）
     */

    private String phone;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
