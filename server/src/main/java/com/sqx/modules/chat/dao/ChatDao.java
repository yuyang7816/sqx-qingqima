package com.sqx.modules.chat.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.chat.entity.Chat;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ChatDao extends BaseMapper<Chat> {

    int insertChat(@Param("chat") Chat chat);

}