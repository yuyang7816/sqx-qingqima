package com.sqx.modules.company.controller.app;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.company.entity.Company;
import com.sqx.modules.company.entity.CompanyPeople;
import com.sqx.modules.company.service.CompanyPeopleService;
import com.sqx.modules.company.service.CompanyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Date;

/**
 * @author fang
 * @date 2020/7/9
 */
@Slf4j
@RestController
@Api(value = "app公司", tags = {"app公司"})
@RequestMapping(value = "/app/company")
public class AppCompanyController {

    @Autowired
    private CompanyService companyService;
    @Autowired
    private CompanyPeopleService companyPeopleService;
    @Autowired
    private UserService userService;

    @Login
    @PostMapping("/insertCompany")
    @ApiOperation("添加公司信息")
    public Result insertCompany(@RequestAttribute Long userId,@RequestBody Company company){
        company.setUserId(userId);
        Company oldCompany = companyService.getOne(new QueryWrapper<Company>().eq("user_id", company.getUserId()));
        company.setStatus(1);
        company.setCreateTime(DateUtils.format(new Date()));
        if(oldCompany!=null){
            company.setCompanyId(oldCompany.getCompanyId());
            companyService.updateById(company);
            companyPeopleService.remove(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId()));
            if(company.getCompanyPeopleList()!=null && !company.getCompanyPeopleList().isEmpty()){
                for (CompanyPeople companyPeople:company.getCompanyPeopleList()){
                    companyPeople.setCompanyId(company.getCompanyId());
                    companyPeople.setCreateTime(DateUtils.format(new Date()));
                    companyPeopleService.save(companyPeople);
                }
            }
        }else{
            companyService.save(company);
            if(company.getCompanyPeopleList()!=null && !company.getCompanyPeopleList().isEmpty()){
                for (CompanyPeople companyPeople:company.getCompanyPeopleList()){
                    companyPeople.setCompanyId(company.getCompanyId());
                    companyPeople.setCreateTime(DateUtils.format(new Date()));
                    companyPeopleService.save(companyPeople);
                }
            }
        }

        UserEntity user = userService.getById(userId);
        if(user.getIsAuthentication()==null){
            user.setIsAuthentication(1);
            userService.updateById(user);
        }
        return Result.success();
    }

    @Login
    @PostMapping("/updateCompany")
    @ApiOperation("修改公司信息")
    public Result updateCompany(@RequestBody Company company){
        company.setStatus(1);
        companyService.updateById(company);
        companyPeopleService.remove(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId()));
        if(company.getCompanyPeopleList()!=null && !company.getCompanyPeopleList().isEmpty()){
            for (CompanyPeople companyPeople:company.getCompanyPeopleList()){
                companyPeople.setCompanyId(company.getCompanyId());
                companyPeople.setCreateTime(DateUtils.format(new Date()));
                companyPeopleService.save(companyPeople);
            }
        }
        return Result.success();
    }


    @GetMapping("/selectCompanyList")
    @ApiOperation("查询公司信息")
    public Result selectCompanyList(Integer page,Integer limit,String companyProvince,String companyCity,String companyDistrict,
                                    String companyName,String companyUserName,Integer status,Long userId,String userName,String phone,
                                    Integer companyType,String companyServiceType){
        IPage<Company> companyIPage = companyService.selectCompanyList(page, limit, companyProvince, companyCity, companyDistrict, companyName, companyUserName,
                status, userId, userName, phone,companyType,companyServiceType,1);
        for (Company company:companyIPage.getRecords()){
            company.setCompanyPeopleList(companyPeopleService.list(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId())));
        }
        return Result.success().put("data",new PageUtils(companyIPage));
    }

    @GetMapping("/selectCompanyById")
    @ApiOperation("查询公司信息详情")
    public Result selectCompanyById(Long companyId){
        Company company = companyService.getById(companyId);
        company.setCompanyPeopleList(companyPeopleService.list(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId())));
        return Result.success().put("data",company);
    }

    @Login
    @GetMapping("/selectCompanyByUserId")
    @ApiOperation("查询自己提交的公司信息")
    public Result selectCompanyByUserId(@RequestAttribute Long userId){
        Company company = companyService.getOne(new QueryWrapper<Company>().eq("user_id", userId));
        if(company!=null){
            company.setCompanyPeopleList(companyPeopleService.list(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId())));
        }
        return Result.success().put("data",company);
    }


}