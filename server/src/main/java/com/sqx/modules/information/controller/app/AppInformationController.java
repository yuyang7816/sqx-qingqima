package com.sqx.modules.information.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.information.entity.Information;
import com.sqx.modules.information.service.InformationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "app信息", tags = {"app信息"})
@RequestMapping(value = "/app/information")
public class AppInformationController {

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

    @GetMapping("/updateInformationContactNum")
    @ApiOperation("增加联系次数")
    public Result updateInformationContactNum(Long id) {
        return informationService.updateInformationContactNum(id);
    }


}
