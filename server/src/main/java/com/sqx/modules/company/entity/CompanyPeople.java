package com.sqx.modules.company.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;

/**
 * @description company_people
 * @author fang
 * @date 2025-06-12
 */
@Data
public class CompanyPeople implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 公司岗位人员id
     */
    private Long companyPositionId;

    /**
     * 公司id
     */
    private Long companyId;

    /**
     * 公司岗位名称
     */
    private String companyPositionName;

    /**
     * 岗位用户名
     */
    private String companyPositionUserName;

    /**
     * 用户电话
     */
    private String companyPositionPhone;

    /**
     * 创建时间
     */
    private String createTime;

    public CompanyPeople() {}
}
