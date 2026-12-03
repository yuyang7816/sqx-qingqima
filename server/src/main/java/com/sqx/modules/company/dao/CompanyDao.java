package com.sqx.modules.company.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.city.entity.City;
import com.sqx.modules.company.entity.Company;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CompanyDao extends BaseMapper<Company> {

    IPage<Company> selectCompanyList(Page<Company> page,String companyProvince,String companyCity,String companyDistrict,
                                     String companyName,String companyUserName,Integer status,Long userId,String userName,String phone,
                                     Integer companyType,String companyServiceType,Integer isUser);

}
