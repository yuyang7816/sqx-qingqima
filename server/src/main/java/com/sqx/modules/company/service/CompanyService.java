package com.sqx.modules.company.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.modules.company.entity.Company;

public interface CompanyService extends IService<Company> {

    IPage<Company> selectCompanyList(Integer page, Integer limit, String companyProvince, String companyCity, String companyDistrict,
                                     String companyName, String companyUserName, Integer status, Long userId, String userName, String phone,
                                     Integer companyType,String companyServiceType,Integer isUser);

}
