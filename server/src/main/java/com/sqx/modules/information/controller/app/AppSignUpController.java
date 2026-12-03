package com.sqx.modules.information.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.information.service.SignUpService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "app活动报名", tags = {"app活动报名"})
@RequestMapping(value = "/app/sign")
public class AppSignUpController {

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
    public Result selectSignList(Integer page, Integer limit, String nickName, String phone,Long userId,Integer status,Long informationId,
                                 Integer integralStatus,String startTime,String endTime) {
        return signUpService.selectSignList(page, limit, nickName, phone,userId,status,informationId,integralStatus,startTime,endTime);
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
