package com.sqx.modules.information.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @description information
 * @author fang
 * @date 2021-05-25
 */
@Data
public class Information implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 信息id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 分类
     */
    private Long classifyId;

    /**
     * 名称
     */
    private String name;

    /**
     * 详情
     */
    private String details;

    /**
     * 封面图
     */
    private String titleImg;

    /**
     * 详情图
     */
    private String img;

    /**
     * 地址
     */
    private String address;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 状态  0待审核  1上架  2下架 3驳回
     */
    private Integer status;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 浏览量
     */
    private Integer pageView;

    /**
     * 联系次数
     */
    private Integer contactNum;

    /**
     * 审核内容
     */
    private String content;


    /**
     * 报名状态 -1不可报名 0待开始 1报名中 2进行中  3已结束
     */
    private Integer activeState;

    /**
     * 报名人数
     */
    private Integer peopleNum;

    /**
     * 活动的开始时间
     */
    private String startTime;
    /**
     * 活动的截止时间
     */
    private String endTime;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 区
     */
    private String district;


    @TableField(exist = false)
    private String distance;

    @TableField(exist = false)
    private Integer signUpStatus;

    @TableField(exist = false)
    private Integer signUpCount;

    public Information() {}
}
