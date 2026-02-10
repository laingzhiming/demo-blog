package com.zhiming.myblog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 文章实体：映射 article 表。
 */
@Data
@TableName("article")
public class Article {
    /**
     * 主键 ID（自增）。
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 文章标题。
     */
    private String title;

    /**
     * 文章正文内容。
     */
    private String content;
}
