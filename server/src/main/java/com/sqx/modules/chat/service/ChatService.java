package com.sqx.modules.chat.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.chat.entity.Chat;

public interface ChatService extends IService<Chat> {

    IPage<Chat> getChatList(Integer page, Integer limit, Chat chat, Integer type);

    Result translate(String content,String to);

    Result speechToText(String content,String chatId);

    void insertChat(Chat chat);

}
