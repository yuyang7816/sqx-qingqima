package com.sqx.modules.information.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.information.entity.Information;
import com.sqx.modules.information.service.InformationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "信息", tags = {"信息"})
@RequestMapping(value = "/information")
public class InformationController {

    @Autowired
    private InformationService informationService;


    @PostMapping("/insertInformation")
    @ApiOperation("添加信息")
    public Result insertFormation(@RequestBody Information information) {
        return informationService.insertInformation(information);
    }


    @GetMapping("/selectInformationList")
    @ApiOperation("查询信息列表")
    public Result selectFormationList(Integer page, Integer limit, String phone, Long classify, String search, Long userId, Integer status,String province,String city,String district) {
        return informationService.selectInformationList(page, limit, phone, classify, search, userId, status,province,city,district);
    }

    @GetMapping("/selectInformationListByHistory")
    @ApiOperation("查询信息足迹")
    public Result selectInformationListByHistory(Integer page, Integer limit, Long userId) {
        return informationService.selectInformationListByHistory(page, limit, userId);
    }

    @PostMapping("/updateInformationStatus")
    @ApiOperation("修改状态")
    public Result updateInformationStatus(Long id) {
        return informationService.updateInformationStatus(id);
    }

    @PostMapping("/updateInformationActivityStatus")
    @ApiOperation("修改报名状态")
    public Result updateInformationActivityStatus(@ApiParam("活动id") Long id,@ApiParam("活动状态 -1不可以报名 0待开始  1报名中  2进行中  3已结束") Integer activeState) {
        return informationService.updateInformationActivityStatus(id,activeState);
    }


    @PostMapping("/auditInformation")
    @ApiOperation("审核信息")
    public Result auditInformation(String ids, String content, Integer status) {
        return informationService.auditInformation(ids, content, status);
    }

    @GetMapping("/selectInformationDetailsById")
    @ApiOperation("查看详细信息")
    public Result selectInformationDetailsById(Long id, String longitude, String latitude, Long userId) {
        return informationService.selectInformationDetails(id, longitude, latitude, userId);
    }

    @PostMapping("/deleteInformationById")
    @ApiOperation("删除信息")
    public Result deleteFormationById(String ids) {
        return informationService.deleteInformationById(ids);
    }

    @PostMapping("/updateInformation")
    @ApiOperation("修改信息")
    public Result updateInformation(@RequestBody Information information) {
        return informationService.updateInformation(information);
    }

    @GetMapping("/updateInformationContactNum")
    @ApiOperation("增加联系次数")
    public Result updateInformationContactNum(Long id) {
        return informationService.updateInformationContactNum(id);
    }

    @PostMapping("/updateInformationActiveState")
    @ApiOperation("当前活动是否可以报名")
    public Result updateInformationActiveState(Long id) {
        return informationService.updateInformationActiveState(id);

    }



}
