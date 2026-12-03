package com.sqx.modules.app.controller.app;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
@RequestMapping("/app/userMoney")
@Api("app 钱包 ")
public class AppUserMoneyController {

    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserService userService;

    @Login
    @GetMapping("/selectConsortiaPersonMoneyDetails")
    @ApiOperation("团队收益明细")
    public Result selectConsortiaPersonMoneyDetails(Integer page, Integer limit, Long byUserId, @RequestAttribute Long userId, Integer classify) {
        return userMoneyDetailsService.selectUserMoneyDetailsUserIdAndByUserId(page, limit, userId, byUserId, classify);
    }


    @GetMapping("/selectMyMoney")
    @Login
    @ApiOperation("我的钱包余额")
    public Result selectMyMoney(@RequestAttribute Long userId) {
        return Result.success().put("data", userMoneyService.selectUserMoneyByUserId(userId));
    }

    /**
     * 我的收益
     */
    @GetMapping("/selectMyProfit")
    @Login
    @ApiOperation("我的收益")
    public Result selectMyProfit(@RequestAttribute Long userId) {
        return Result.success().put("data", userMoneyService.selectMyProfit(userId));
    }



    /**
     * 余额明细
     */
    @GetMapping("/balanceDetailed")
    @Login
    @ApiOperation("余额明细")
    public Result balanceDetailed(@RequestAttribute Long userId, Long page, Long limit) {
        Page<UserMoneyDetails> pages = new Page<>(page, limit);
        return Result.success().put("data", userMoneyService.balanceDetailed(userId, pages));
    }

    @GetMapping("/selectUserMoneyDetailsByUserId")
    @Login
    @ApiOperation("查询用户余额明细")
    public Result selectUserMoneyDetailsByUserId(Long userId, Long page, Long limit) {
        Page<UserMoneyDetails> pages = new Page<>(page, limit);
        return Result.success().put("data", userMoneyService.balanceDetailed(userId, pages));
    }

    @GetMapping("/selectInviteMoneyDetailsUserId")
    @Login
    @ApiOperation("收益")
    public Result selectInviteMoneyDetailsUserId(@RequestAttribute Long userId, Long page, Long limit) {
        Page<UserMoneyDetails> pages = new Page<>(page, limit);
        return Result.success().put("data", userMoneyService.selectInviteMoneyDetailsUserId(userId, pages));
    }



    @Login
    @GetMapping("/selectShopUserMoneyDetailsList")
    @ApiOperation("余额明细")
    public Result selectShopUserMoneyDetailsList(@RequestAttribute Long userId, Long page, Long limit) {
        Page<UserMoneyDetails> pages = new Page<>(page, limit);
        return Result.success().put("data", userMoneyService.selectShopUserMoneyDetailsList(userId, pages));
    }

    @Login
    @PostMapping("/transferAccounts")
    @ApiOperation("转账")
    public Result transferAccounts(@RequestAttribute Long userId,String phone,BigDecimal money){
        return userMoneyService.transferAccounts(userId, phone, money);
    }

    @Login
    @GetMapping("/selectUserMoneyByUserId")
    @ApiOperation("查询钱包余额")
    public Result selectUserMoneyByUserId(Long userId) {
        return Result.success().put("data", userMoneyService.selectUserMoneyByUserId(userId));
    }



    @Login
    @GetMapping("/selectUserVipExp")
    @ApiOperation("消费明细")
    public Result selectUserVipExp(Integer page,Integer limit,@RequestAttribute Long userId,String userName,String phone,
                                   String startTime,String endTime,String ordersNo) {
        return Result.success().put("data", userService.selectUserVipExp(page, limit, userId, userName, phone, startTime, endTime, ordersNo));
    }

    @Login
    @GetMapping("/selectMoneyUserVipExp")
    @ApiOperation("消费总金额")
    public Result selectMoneyUserVipExp(@RequestAttribute Long userId,String startTime,String endTime) {
        return Result.success().put("data", userService.selectMoneyUserVipExp(userId, startTime, endTime));
    }

    @Login
    @GetMapping("/selectMoneyUserVipExps")
    @ApiOperation("消费总金额")
    public Result selectMoneyUserVipExps(Long userId,String startTime,String endTime) {
        return Result.success().put("data", userService.selectMoneyUserVipExp(userId, startTime, endTime));
    }

}
