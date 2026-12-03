package com.sqx.modules.chat.controller.app;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.chat.entity.Chat;
import com.sqx.modules.chat.service.ChatService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;


@Slf4j
@RestController
@RequestMapping("/app/question/")
public class ZnChatController {

    @Autowired
    private ChatService chatService;

    /**
     * 获取问题记录列表
     *
     * @param page
     * @param limit
     * @param chat
     * @return
     */
    @Login
    @GetMapping("getChatList")
    public Result getChatList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, Integer type,Chat chat) {
        chat.setUserId(userId);
        return Result.success().put("data", chatService.getChatList(page, limit, chat,type));
    }

    @GetMapping("getGoodChatList")
    public Result getGoodChatList(Integer page, Integer limit,Integer messageType) {
        return Result.success().put("data", new PageUtils(chatService.page(new Page<>(page,limit),
                new QueryWrapper<Chat>().eq("good",1).eq(messageType!=null,"message_type",messageType).orderByAsc("sort"))));
    }

    @Login
    @PostMapping("deleteChatList")
    @ApiOperation("清空聊天记录")
    public Result deleteChatList(@RequestAttribute Long userId){
        chatService.update(
                null,
                Wrappers.<Chat>lambdaUpdate()
                        .set(Chat::getIsDelete, 1)
                        .eq(Chat::getUserId, userId)
        );
        return Result.success();
    }

    @Login
    @PostMapping("deleteChat")
    @ApiOperation("清空聊天记录")
    public Result deleteChat(Long chatId){
        Chat chat = chatService.getById(chatId);
        chat.setIsDelete(1);
        chatService.updateById(chat);
        return Result.success();
    }

    @Login
    @PostMapping("translate")
    @ApiOperation("文字翻译")
    public Result translate(@RequestBody JSONObject jsonObject){
        String content = jsonObject.getString("content");
        String to = jsonObject.getString("to");
        return chatService.translate(content,to);
    }


    @Login
    @PostMapping("speechToText")
    @ApiOperation("语音转文字")
    public Result speechToText(@RequestBody JSONObject jsonObject){
        String content = jsonObject.getString("content");
        String chatId = jsonObject.getString("chatId");
        return chatService.speechToText(content,chatId);
    }

    @Login
    @PostMapping("chatCount")
    @ApiOperation("获取今日提问钻石")
    public Result chatCount(@RequestAttribute("userId") Long userId,Integer messageType) {
        int count1 = chatService.count(new QueryWrapper<Chat>()
                .eq("user_id", userId).eq("free",1)
                .eq("message_type",messageType)
                .like("create_time", DateUtils.formatY(new Date())));
        return Result.success().put("data",count1);
    }



}
