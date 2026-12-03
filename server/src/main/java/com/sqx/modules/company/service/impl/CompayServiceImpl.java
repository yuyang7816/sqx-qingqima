package com.sqx.modules.company.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.company.dao.CompanyDao;
import com.sqx.modules.company.entity.Company;
import com.sqx.modules.company.service.CompanyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class CompayServiceImpl extends ServiceImpl<CompanyDao, Company> implements CompanyService {

    @Override
    public IPage<Company> selectCompanyList(Integer page,Integer limit, String companyProvince, String companyCity, String companyDistrict,
                                     String companyName, String companyUserName, Integer status, Long userId, String userName, String phone,
                                            Integer companyType,String companyServiceType,Integer isUser){
        return baseMapper.selectCompanyList(new Page<>(page,limit), companyProvince, companyCity, companyDistrict, companyName,
                companyUserName, status, userId, userName, phone,companyType,companyServiceType,isUser);
    }

}
