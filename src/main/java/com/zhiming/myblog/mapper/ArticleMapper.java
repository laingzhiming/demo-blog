package com.zhiming.myblog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhiming.myblog.entity.Article;
import org.apache.ibatis.annotations.Mapper;

/**
 * Article 表的 Mapper：继承 BaseMapper 后拥有基础 CRUD。
 */
@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}
