package com.sqx.modules.information.dao;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.information.entity.ArticleBrowsingHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

/**
 * @author fang
 * @date 2020/8/4
 */
@Mapper
public interface ArticleBrowsingHistoryDao extends BaseMapper<ArticleBrowsingHistory> {

    ArticleBrowsingHistory selectCount(@Param("articleId") Long articleId, @Param("userId") Long userId);

    IPage<ArticleBrowsingHistory> selectArticleBrowsingHistoryList(Page<ArticleBrowsingHistory> page, @Param("userId") Long userId);

    int updateCreateTimeById(@Param("id") Long id, @Param("createTime") Date createTime);



}
