package com.sqx.modules.company.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @description company
 * @author fang
 * @date 2025-06-12
 */
@Data
public class Company implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 公司id
     */
    private Long companyId;

    /**
     * 公司名称
     */
    private String companyName;

    /**
     * 联系人
     */
    private String companyUserName;

    /**
     * 电话
     */
    private String companyUserPhone;

    /**
     * 省
     */
    private String companyProvince;

    /**
     * 市
     */
    private String companyCity;

    /**
     * 区
     */
    private String companyDistrict;

    /**
     * 详细地址
     */
    private String companyAddress;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 封面图
     */
    private String companyCoverImg;

    /**
     * 详情图
     */
    private String companyDetailsImg;

    /**
     * 公司介绍
     */
    private String companyDetails;

    /**
     * 状态 1待审核 2通过 3拒绝
     */
    private Integer status;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 企业类型 1普通 2理事
     */
    private Integer companyType;

    /**
     * 服务类型
     */
    private String companyServiceType;

    @TableField(exist = false)
    private List<CompanyPeople> companyPeopleList;

    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String phone;

    public Company() {}
}