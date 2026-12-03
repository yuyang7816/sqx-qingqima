package com.sqx.modules.app.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.annotation.SysLog;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.LoginUser;
import com.sqx.modules.app.dao.UserCertificationDao;
import com.sqx.modules.app.dao.UserMoneyDao;
import com.sqx.modules.app.entity.*;
import com.sqx.modules.app.response.HomeMessageResponse;
import com.sqx.modules.app.response.UserMessageResponse;
import com.sqx.modules.app.service.*;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.company.entity.Company;
import com.sqx.modules.company.service.CompanyService;
import com.sqx.modules.information.entity.Information;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.information.service.InformationService;
import com.sqx.modules.information.service.SignUpService;
import com.sqx.modules.integral.entity.UserIntegral;
import com.sqx.modules.integral.service.UserIntegralService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.sys.controller.AbstractController;
import com.sqx.modules.utils.AmountCalUtils;
import com.sqx.modules.utils.HttpClientUtil;
import com.sqx.modules.utils.SenInfoCheckUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author fang
 * @date 2020/7/30
 */
@RestController
@Api(value = "用户管理", tags = {"用户管理"})
@RequestMapping(value = "/user")
public class UserController  extends AbstractController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserCertificationDao userCertificationDao;
    @Autowired
    private UserCertificationService userCertificationService;
    @Autowired
    private UserIntegralService userIntegralService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private InformationService informationService;
    @Autowired
    private CompanyService companyService;
    @Autowired
    private SignUpService signUpService;

    @PostMapping("/insertUser")
    @ApiOperation("添加用户")
    @ResponseBody
    public Result insertUser(@RequestBody UserEntity userEntity) {
        return userService.insertUser(userEntity);
    }


    @RequestMapping(value = "/selectUserByInvitationCode", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserByInvitationCode(String invitationCode) {
        Map<String, Object> map = new HashMap<>();
        UserEntity userEntity = userService.queryByInvitationCode(invitationCode);
        Long userId=userEntity.getUserId();
        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
        //查询用户钱包
        Double inviteMoney = userMoney.getInviteMoney().doubleValue();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = simpleDateFormat.format(new Date());
        //查询本月提现
        Double income = userMoneyDetailsService.monthIncome(date, userId);
        //查询邀请人数
        int count = userService.queryInviterCount(userEntity.getInvitationCode());
        UserIntegral userIntegral = userIntegralService.selectById(userId);
        UserCertification userCertification = userCertificationDao.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userId));
        map.put("userCertification", userCertification);
        map.put("userEntity", userEntity);
        map.put("money", userMoney.getMoney());
        map.put("shopMoney", userMoney.getShopMoney());
        map.put("inviteMoney", inviteMoney);
        map.put("income", income);
        map.put("count", count);
        map.put("userIntegral", userIntegral.getIntegralNum());
        return Result.success().put("data", map);
    }


    @RequestMapping(value = "/{userId}", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserById(@ApiParam("用户id") @PathVariable Long userId) {
        Map<String, Object> map = new HashMap<>();
        UserEntity userEntity = userService.queryByUserId(userId);
        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);

        //查询用户钱包

        Double inviteMoney = userMoney.getInviteMoney().doubleValue();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = simpleDateFormat.format(new Date());
        //查询本月提现
        Double income = userMoneyDetailsService.monthIncome(date, userId);
        //查询邀请人数
        int count = userService.queryInviterCount(userEntity.getInvitationCode());
        UserIntegral userIntegral = userIntegralService.selectById(userId);
        UserCertification userCertification = userCertificationDao.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userId));
        map.put("userCertification", userCertification);
        map.put("userEntity", userEntity);
        map.put("money", userMoney.getMoney());
        map.put("shopMoney", userMoney.getShopMoney());
        map.put("inviteMoney", inviteMoney);
        map.put("income", income);
        map.put("count", count);
        map.put("userIntegral", userIntegral.getIntegralNum());
        return Result.success().put("data", map);
    }

    @RequestMapping(value = "/addCannotMoney/{userId}/{money}/{type}", method = RequestMethod.POST)
    @ApiOperation("修改金额")
    @ResponseBody
    public Result addCannotMoney(@PathVariable("userId") Long userId,@PathVariable("money") Double money,@PathVariable("type") Integer type,Integer isVip){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = simpleDateFormat.format(new Date());
        if(type==1){
            userMoneyService.updateMoney(1,userId,money);
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setMoney(BigDecimal.valueOf(money));
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setContent("系统充值："+money);
            userMoneyDetails.setTitle("系统充值金额");
            userMoneyDetails.setType(1);
            userMoneyDetails.setCreateTime(format);
            userMoneyDetailsService.save(userMoneyDetails);
        }else{
            userMoneyService.updateMoney(2,userId,money);
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setMoney(BigDecimal.valueOf(money));
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setContent("系统减少："+money);
            userMoneyDetails.setTitle("系统减少金额");
            userMoneyDetails.setType(2);
            userMoneyDetails.setCreateTime(format);
            userMoneyDetailsService.save(userMoneyDetails);
        }
        return Result.success();
    }

    @RequestMapping(value = "/updateInviteMoney/{userId}/{money}/{type}", method = RequestMethod.POST)
    @ApiOperation("修改收益金额")
    @ResponseBody
    public Result updateInviteMoney(@PathVariable("userId") Long userId,@PathVariable("money") Double money,@PathVariable("type") Integer type){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = simpleDateFormat.format(new Date());
        if(type==1){
            userMoneyService.updateInviteMoney(1,userId,money);
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setMoney(BigDecimal.valueOf(money));
            userMoneyDetails.setClassify(3);
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setContent("系统增加："+money);
            userMoneyDetails.setTitle("系统修改收益");
            userMoneyDetails.setType(1);
            userMoneyDetails.setCreateTime(format);
            userMoneyDetailsService.save(userMoneyDetails);
        }else{
            userMoneyService.updateInviteMoney(2,userId,money);
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setMoney(BigDecimal.valueOf(money));
            userMoneyDetails.setClassify(3);
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setContent("系统减少："+money);
            userMoneyDetails.setTitle("系统修改收益");
            userMoneyDetails.setType(2);
            userMoneyDetails.setCreateTime(format);
            userMoneyDetailsService.save(userMoneyDetails);
        }
        return Result.success();
    }


    @RequestMapping(value = "/selectUserList", method = RequestMethod.GET)
    @ApiOperation("查询所有用户列表")
    @ResponseBody
    public Result selectUserList(Integer page, Integer limit,
                                 @ApiParam("用户id 手机号 昵称 模糊搜索") String phone,
                                 @ApiParam("性别 1男 2女") Integer sex,
                                 @ApiParam("来源  ") String platform,
                                 @ApiParam("手机终端") String sysPhone,
                                 @ApiParam("-1所有人 0普通用户 1会员用户") Integer member,
                                 @ApiParam("开始时间") String startTime,
                                 @ApiParam("结束时间") String endTime,
                                 @ApiParam("用户昵称") String userName,
                                 @ApiParam("邀请码") String inviterCode,
                                 @ApiParam("状态 1正常 2封禁") Integer status,
                                 @ApiParam(" 1普通用户 2团长 3保洁") Integer isAuthentication,Integer flag,String date,
                                 Long tearoomId,Integer isRate,Integer isVip,Integer vipIndex,Integer moneyUser,
                                 String vipNo,Integer isBirthday,String birthdayMonth,Integer integralNum,
                                 String ordersStartTime,String ordersEndTime,Integer userVipDetails) {
        return Result.success().put("data", userService.selectUserPage(page, limit, phone, sex, platform, sysPhone, status,member,
                startTime,endTime,userName,inviterCode,isAuthentication,flag,date,tearoomId,isRate,isVip,vipIndex,moneyUser,vipNo,
                isBirthday,birthdayMonth,integralNum,ordersStartTime,ordersEndTime,userVipDetails));
    }

    @RequestMapping(value = "/selectUserLists", method = RequestMethod.GET)
    @ApiOperation("查询所有用户列表")
    @ResponseBody
    public Result selectUserLists(Integer page, Integer limit,
                                  @ApiParam("用户id 手机号 昵称 模糊搜索") String phone,
                                  @ApiParam("性别 1男 2女") Integer sex,
                                  @ApiParam("来源  ") String platform,
                                  @ApiParam("手机终端") String sysPhone,
                                  @ApiParam("-1所有人 0普通用户 1会员用户") Integer member,
                                  @ApiParam("开始时间") String startTime,
                                  @ApiParam("结束时间") String endTime,
                                  @ApiParam("用户昵称") String userName,
                                  @ApiParam("状态 1正常 2封禁") Integer status,
                                  @ApiParam("-1全部用户  0普通用户  1陪玩管用户") Integer isAuthentication,Integer flag,String date,
                                  Long tearoomId,Integer isRate,Integer isVip,Integer vipIndex,Integer moneyUser,String vipNo,
                                  Integer isBirthday,String birthdayMonth,Integer integralNum,
                                  String ordersStartTime,String ordersEndTime,Integer userVipDetails) {
        String inviterCode=getUser().getInviterCode();
        return Result.success().put("data", userService.selectUserPage(page, limit, phone, sex, platform, sysPhone, status,member,
                startTime,endTime,userName,inviterCode,isAuthentication,flag,date,tearoomId,isRate,isVip,vipIndex,moneyUser,vipNo,
                isBirthday,birthdayMonth,integralNum,ordersStartTime,ordersEndTime,userVipDetails));
    }


    @RequestMapping(value = "/deleteUserByUserId/{userId}", method = RequestMethod.POST)
    @ApiOperation("删除用户")
    @ResponseBody
    public Result deleteUserByUserId(@PathVariable("userId") Long userId,Long messageId) {
        userService.removeById(userId);
        if(messageId!=null){
            MessageInfo messageInfo = messageService.getById(messageId);
            if(messageInfo!=null){
                messageInfo.setStatus(1);
                messageService.updateById(messageInfo);
            }
        }
        return Result.success();
    }

    @RequestMapping(value = "/updateUserByUserId", method = RequestMethod.POST)
    @ApiOperation("修改用户")
    @ResponseBody
    public Result updateUserByUserId(@RequestBody UserEntity userEntity) {
        UserEntity userEntity1 = userService.selectUserById(userEntity.getUserId());
        if(StringUtils.isNotBlank(userEntity.getPhone())){
            if(userEntity1.getPhone()!=null && !userEntity1.getPhone().equals(userEntity.getPhone())){
                int phone = userService.count(new QueryWrapper<UserEntity>().eq("phone", userEntity.getPhone()));
                if(phone>0){
                    return Result.error("当前手机号已被注册！");
                }
            }
        }
        if(StringUtils.isNotBlank(userEntity.getInvitationCode())){
            userService.update(null, Wrappers.<UserEntity>lambdaUpdate()
                    .set(UserEntity::getInviterCode,userEntity.getInvitationCode())
                    .eq(UserEntity::getInviterCode,userEntity1.getInvitationCode()));
        }
        userService.updateById(userEntity);
        return Result.success();
    }


    @PostMapping("/updateUserIntInviterCode")
    @ApiOperation("修改用户邀请人邀请码")
    public Result updateUserIntInviterCode(Long userId,String inviterCode){
        UserEntity userEntity = userService.selectUserById(userId);
        UserEntity userEntity1 = userService.queryByInvitationCode(inviterCode);
        if(userEntity1==null){
            return Result.error("邀请码用户不存在！");
        }
        userEntity.setInviterCode(inviterCode);
        userService.updateById(userEntity);
        return Result.success();
    }


    @RequestMapping(value = "/updateUserStatusByUserId", method = RequestMethod.GET)
    @ApiOperation("禁用或启用用户")
    @ResponseBody
    public Result updateUserByUserId(Long userId) {
        UserEntity byId = userService.getById(userId);
        if (byId.getStatus().equals(1)) {
            byId.setStatus(2);
        } else {
            byId.setStatus(1);
        }
        userService.updateById(byId);
        return Result.success();
    }


    /**
     * 获取openid
     *
     * @param code 微信code
     * @return openid
     */
    @GetMapping("/openId/{code:.+}/{userId}")
    @ApiOperation("根据code获取openid")
    public Result getOpenid(@PathVariable("code") String code, @PathVariable("userId") Long userId) {
        return userService.getOpenId(code, userId);
    }

    /**
     * 信息分析
     *
     * @return
     */
    @GetMapping("/homeMessage")
    @ApiOperation("信息分析")
    public Result homeMessage() {

        int totalUsers = userService.queryUserCount(0, null);
        int newUsers = userService.queryUserCount(1, null);
        int monthUsers = userService.queryUserCount(2, null);
        int yearUsers = userService.queryUserCount(3, null);

        int messageCount = messageService.count(new QueryWrapper<MessageInfo>().in("state",  4));
        int nowMessageCount = messageService.count(new QueryWrapper<MessageInfo>().in("state",  4)
                .like("create_at",DateUtils.format(new Date(),"yyyy-MM-dd")));
        int monthMessageCount = messageService.count(new QueryWrapper<MessageInfo>().in("state", 4)
                .like("create_at",DateUtils.format(new Date(),"yyyy-MM")));
        int yearMessageCount = messageService.count(new QueryWrapper<MessageInfo>().in("state",  4)
                .like("create_at",DateUtils.format(new Date(),"yyyy")));

        int activityCount = informationService.count(new QueryWrapper<Information>());
        int nowActivityCount = informationService.count(new QueryWrapper<Information>()
                .like("create_time",DateUtils.format(new Date(),"yyyy-MM-dd")));
        int monthActivityCount = informationService.count(new QueryWrapper<Information>()
                .like("create_time",DateUtils.format(new Date(),"yyyy-MM")));
        int yearActivityCount = informationService.count(new QueryWrapper<Information>()
                .like("create_time",DateUtils.format(new Date(),"yyyy")));

        Map<String,Object> result=new HashMap<>();
        result.put("totalUsers",totalUsers);
        result.put("newUsers",newUsers);
        result.put("monthUsers",monthUsers);
        result.put("yearUsers",yearUsers);
        result.put("messageCount",messageCount);
        result.put("nowMessageCount",nowMessageCount);
        result.put("monthMessageCount",monthMessageCount);
        result.put("yearMessageCount",yearMessageCount);
        result.put("activityCount",activityCount);
        result.put("nowActivityCount",nowActivityCount);
        result.put("monthActivityCount",monthActivityCount);
        result.put("yearActivityCount",yearActivityCount);
        return Result.success().put("data", result);
    }

    /**
     * 接单分析
     *
     * @return
     */
    @GetMapping("/takingOrdersMessage")
    @ApiOperation("接单分析")
    public Result takingOrdersMessage(Long page, Long limit, String date, Long type) {
        Page<Map<String, Object>> iPage = new Page<>(page, limit);
        return userService.takingOrdersMessage(iPage, type, date);
    }

    /**
     * 用户分析
     */
    @GetMapping("/userMessage")
    @ApiOperation("用户分析")
    public Result userMessage(String date) {
        int count = userService.count(new QueryWrapper<UserEntity>().like("create_time", date));
        int count1 = userService.count(new QueryWrapper<UserEntity>().like("create_time", date).eq("is_authentication",1));
        int count2 = userService.count(new QueryWrapper<UserEntity>().like("create_time", date).isNull("is_authentication"));
        Map<String,Object> result=new HashMap<>();
        result.put("count",count);
        result.put("count1",count1);
        result.put("count2",count2);
        return Result.success().put("data", result);
    }

    @GetMapping("/activityCount")
    @ApiOperation("活动分析")
    public Result activityCount(String date) {
        int activityCount = informationService.count(new QueryWrapper<Information>().like("create_time", date));
        int signUpCount = signUpService.count(new QueryWrapper<SignUp>().like("create_time", date));
        Map<String,Object> result=new HashMap<>();
        result.put("activityCount",activityCount);
        result.put("signUpCount",signUpCount);
        return Result.success().put("data", result);
    }

    @GetMapping("/userPlatform")
    @ApiOperation("用户来源统计")
    public Result userPlatForm(String data,Integer type){
        int appCount = userService.userPlatform("app", data, type);
        int wxCount = userService.userPlatform("小程序", data, type);
//        int qq = userService.userPlatform("qq", data, type);
        int wx = userService.userPlatform("公众号", data, type);


        int userCount = userService.queryUserCount(type, data);
        int userPhoneCount = userService.queryUserByPhoneCount(type, data);
        int userNullPhoneCount = userService.queryUserByNullPhoneCount(type, data);
        int userTearoomCount = userService.queryUserTearoomCount(type, data);
        Map<String,Object> result=new HashMap<>();
        result.put("appCount",appCount);result.put("wxCount",wxCount);
        result.put("userCount",userCount);result.put("userPhoneCount",userPhoneCount);
        result.put("wx",wx);
        result.put("userNullPhoneCount",userNullPhoneCount);result.put("userTearoomCount",userTearoomCount);
        return Result.success().put("data",result);
    }

    @GetMapping("/selectUserByOrdersCount")
    @ApiOperation("根据接单数量进行排序")
    public Result selectUserByOrdersCount(Integer page,Integer limit){
        return userService.selectUserByOrdersCount(page, limit);
    }

    @GetMapping("/selectUserCountStatisticsByTime")
    @ApiOperation("用户统计")
    public Result selectUserCountStatisticsByTime(String startTime,String endTime){
        List<Integer> userCountList=new ArrayList<>();
        List<String> year=new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar=Calendar.getInstance();
        Date parse = null;
        try {
            parse = simpleDateFormat.parse(startTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        calendar.setTime(parse);
        while (true){
            String dateTime = simpleDateFormat.format(calendar.getTime());
            int i = userService.queryUserCount(1, dateTime);
            userCountList.add(i);
            year.add(dateTime);
            if(dateTime.equals(endTime)){
                break;
            }
            calendar.add(Calendar.DATE,1);
        }
        Map<String,Object> result=new HashMap<>();
        result.put("userCountList",userCountList);
        result.put("year",year);
        return Result.success().put("data",result);
    }

    @GetMapping("/selectCompanyCountStatisticsByTime")
    @ApiOperation("公司统计")
    public Result selectCompanyCountStatisticsByTime(String startTime,String endTime){
        List<Integer> companyCountList=new ArrayList<>();
        List<String> year=new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar=Calendar.getInstance();
        Date parse = null;
        try {
            parse = simpleDateFormat.parse(startTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        calendar.setTime(parse);
        while (true){
            String dateTime = simpleDateFormat.format(calendar.getTime());
            int i = companyService.count(new QueryWrapper<Company>().like("create_time",dateTime));
            companyCountList.add(i);
            year.add(dateTime);
            if(dateTime.equals(endTime)){
                break;
            }
            calendar.add(Calendar.DATE,1);
        }
        Map<String,Object> result=new HashMap<>();
        result.put("companyCountList",companyCountList);
        result.put("year",year);
        return Result.success().put("data",result);
    }


}