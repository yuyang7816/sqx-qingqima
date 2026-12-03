package com.sqx.modules.company.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.response.UserMessageResponse;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.city.entity.City;
import com.sqx.modules.city.service.CityService;
import com.sqx.modules.company.entity.Company;
import com.sqx.modules.company.entity.CompanyPeople;
import com.sqx.modules.company.service.CompanyPeopleService;
import com.sqx.modules.company.service.CompanyService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.checkerframework.checker.units.qual.C;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author fang
 * @date 2020/7/9
 */
@Slf4j
@RestController
@Api(value = "公司", tags = {"公司"})
@RequestMapping(value = "/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;
    @Autowired
    private CompanyPeopleService companyPeopleService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private UserService userService;

    @PostMapping("/insertCompany")
    @ApiOperation("添加公司信息")
    public Result insertCompany(@RequestBody Company company){
        Company oldCompany = companyService.getOne(new QueryWrapper<Company>().eq("user_id", company.getUserId()));
        if(oldCompany!=null){
            return Result.error("您已经提交过了信息了");
        }
        company.setCreateTime(DateUtils.format(new Date()));
        companyService.save(company);
        if(company.getCompanyPeopleList()!=null && !company.getCompanyPeopleList().isEmpty()){
            for (CompanyPeople companyPeople:company.getCompanyPeopleList()){
                companyPeople.setCompanyId(company.getCompanyId());
                companyPeople.setCreateTime(DateUtils.format(new Date()));
                companyPeopleService.save(companyPeople);
            }
        }
        return Result.success();
    }

    @PostMapping("/updateCompany")
    @ApiOperation("修改公司信息")
    public Result updateCompany(@RequestBody Company company){
        Company oldCompany = companyService.getById(company.getCompanyId());
        if(oldCompany.getStatus()==1 && company.getStatus()!=1){
            MessageInfo messageInfo=new MessageInfo();
            messageInfo.setTitle("企业审核通知");
            if(company.getStatus()==2){
                messageInfo.setContent("系统通过了您的企业认证信息");
            }else{
                messageInfo.setContent("系统驳回了您的企业认证信息");
            }
            UserEntity userEntity = userService.selectUserById(oldCompany.getUserId());
            messageInfo.setState(String.valueOf(5));
            messageInfo.setUserName(userEntity.getUserName());
            messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
            messageInfo.setCreateAt(DateUtils.format(new Date()));
            messageInfo.setIsSee("0");
            messageService.saveBody(messageInfo);
        }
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

    @PostMapping("/deleteCompany")
    @ApiOperation("删除公司信息")
    public Result deleteCompany(Long companyId){
        companyService.removeById(companyId);
        companyPeopleService.remove(new QueryWrapper<CompanyPeople>().eq("company_id",companyId));
        return Result.success();
    }

    @GetMapping("/selectCompanyList")
    @ApiOperation("查询公司信息")
    public Result selectCompanyList(Integer page,Integer limit,String companyProvince,String companyCity,String companyDistrict,
                                    String companyName,String companyUserName,Integer status,Long userId,String userName,String phone,
                                    Integer companyType,String companyServiceType){
        IPage<Company> companyIPage = companyService.selectCompanyList(page, limit, companyProvince, companyCity, companyDistrict, companyName, companyUserName,
                status, userId, userName, phone,companyType,companyServiceType,null);
        for (Company company:companyIPage.getRecords()){
            company.setCompanyPeopleList(companyPeopleService.list(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId())));
        }
        return Result.success().put("data",new PageUtils(companyIPage));
    }

    @GetMapping("/selectCompanyByUserId")
    @ApiOperation("查询自己提交的公司信息")
    public Result selectCompanyByUserId(Long userId){
        Company company = companyService.getOne(new QueryWrapper<Company>().eq("user_id", userId));
        if(company!=null){
            company.setCompanyPeopleList(companyPeopleService.list(new QueryWrapper<CompanyPeople>().eq("company_id",company.getCompanyId())));
        }
        return Result.success().put("data",company);
    }

    /**
     * 用户分析
     */
    @GetMapping("/selectCompanyCount")
    @ApiOperation("公司统计")
    public Result selectCompanyCount(String time) {
        int count = companyService.count(new QueryWrapper<Company>().like("create_time", time));
        int count1 = companyService.count(new QueryWrapper<Company>().eq("status",1).like("create_time", time));
        int count2 = companyService.count(new QueryWrapper<Company>().eq("status",2).like("create_time", time));
        int count3 = companyService.count(new QueryWrapper<Company>().eq("status",3).like("create_time", time));
        Map<String,Object> result=new HashMap<>();
        result.put("count",count);
        result.put("count1",count1);
        result.put("count2",count2);
        result.put("count3",count3);
        return Result.success().put("data", result);
    }

}