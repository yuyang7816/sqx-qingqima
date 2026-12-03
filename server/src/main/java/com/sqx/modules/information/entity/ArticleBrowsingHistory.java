package com.sqx.modules.information.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 *  浏览记录
 * @author fang 2020-05-29
 */
@Data
@TableName("article_browsing_history")
public class ArticleBrowsingHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 浏览记录id
     */

    private Long id;

    /**
     * 文章id
     */

    private Long articleId;

    /**
     * 用户id
     */

    private Long userId;

    /**
     * 创建时间
     */

    private String createTime;

}
