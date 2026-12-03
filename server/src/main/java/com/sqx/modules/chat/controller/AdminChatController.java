package com.sqx.modules.chat.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.chat.entity.Chat;
import com.sqx.modules.chat.service.ChatService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Slf4j
@RestController
@RequestMapping("/admin/question")
public class AdminChatController {

    @Autowired
    private ChatService chatService;

    /**
     * 获取问题记录列表
     *
     * @param userId
     * @param page
     * @param limit
     * @param chat
     * @return
     */
    @GetMapping("getChatList")
    public Result getChatList(Long userId, Integer page, Integer limit, Integer type,Chat chat) {
        chat.setUserId(userId);
        return Result.success().put("data", chatService.getChatList(page, limit, chat,type));
    }

    @PostMapping("/saveChat")
    @ApiOperation("添加聊天记录")
    public Result saveChat(@RequestBody Chat chat){
        chat.setCreateTime(DateUtils.format(new Date()));
        chatService.save(chat);
        return Result.success();
    }


    @PostMapping("/updateChat")
    @ApiOperation("修改聊天记录")
    public Result updateChat(@RequestBody Chat chat){
        chatService.updateById(chat);
        return Result.success();
    }

    @PostMapping("/deleteChat")
    @ApiOperation("删除聊天记录")
    public Result deleteChat(Long chatId){
        chatService.removeById(chatId);
        return Result.success();
    }


    @PostMapping("translate")
    @ApiOperation("文字翻译")
    public Result translate(@RequestBody JSONObject jsonObject){
        String content = jsonObject.getString("content");
        String to = jsonObject.getString("to");
        return chatService.translate(content,to);
    }

    @ApiOperation("提问统计")
    @GetMapping("/chatCount")
    public Result chatCount(String time, Integer flag){
        if(flag==2){
            time=time.substring(0,7);
        }else if(flag==3){
            time=time.substring(0,4);
        }
        int textCount = chatService.count(new QueryWrapper<Chat>().eq("message_type", 1).like("create_time",time));
        int imageCount = chatService.count(new QueryWrapper<Chat>().eq("message_type", 2).like("create_time",time));
        Map<String,Object> result=new HashMap<>();
        result.put("textCount",textCount);
        result.put("imageCount",imageCount);
        return Result.success().put("data",result);
    }



    public static String getAccessToken(String apiKey, String secretKey) {
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
        okhttp3.RequestBody body = okhttp3.RequestBody.create(mediaType, "grant_type=client_credentials&client_id=" + apiKey
                + "&client_secret=" + secretKey);
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/oauth/2.0/token")
                .method("POST", body)
                .addHeader("Content-Type", "application/x-www-form-urlencoded")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            return new org.json.JSONObject(response.body().string()).getString("access_token");
        } catch (IOException e) {
            e.printStackTrace();
            log.error("获取百度token失败：" + e.getMessage(), e);
        }
        return null;
    }


}
