package com.sqx.modules.information.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.information.service.SignUpService;
import com.sqx.modules.utils.excel.ExcelData;
import com.sqx.modules.utils.excel.ExportExcelUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

@RestController
@Api(value = "活动报名", tags = {"活动报名"})
@RequestMapping(value = "/sign")
public class SignUpController {
    @Autowired
    private SignUpService signUpService;

    @PostMapping("/insertSign")
    @ApiOperation("报名")
    public Result insertSign(@RequestBody SignUp signUp) {
        return signUpService.insertSign(signUp);
    }

    @PostMapping("/updateSignStatus")
    @ApiOperation("取消报名")
    public Result updateSignStatus(Long id) {
        return signUpService.updateSignStatus(id);
    }

    @GetMapping("/selectSignList")
    @ApiOperation("查询报名列表")
    public Result selectSignList(Integer page, Integer limit, String nickName, String phone,Long userId,Integer status,
                                 Long informationId,Integer integralStatus,String startTime,String endTime) {
        return signUpService.selectSignList(page, limit, nickName, phone,userId,status,informationId,integralStatus,startTime,endTime);
    }

    @GetMapping("/excelSignList")
    @ApiOperation("导出订单列表")
    public void excelSignList(String nickName, String phone,Long userId,Integer status,Long informationId,
                                        Integer integralStatus,String startTime,String endTime ,HttpServletResponse response) throws Exception{
        ExcelData excelData = signUpService.excelSignList(nickName, phone, userId, status, informationId, integralStatus,startTime,endTime);
        ExportExcelUtils.exportExcel(response,"订单列表.xlsx",excelData);
    }

    @PostMapping("/deleteSignById")
    @ApiOperation("删除报名信息")
    public Result deleteFormationById(String ids) {
        return signUpService.deleteInformationById(ids);
    }

    @PostMapping("/updateSign")
    @ApiOperation("修改报名信息")
    public Result updateSign(@RequestBody SignUp signUp) {
        return signUpService.updateSign(signUp);
    }

    @GetMapping("/selectSignById")
    @ApiOperation("查看报名的信息")
    public Result selectSignById(Long id) {
        return signUpService.selectSignById(id);
    }


}
