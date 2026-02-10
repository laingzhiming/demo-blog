package com.zhiming.myblog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhiming.myblog.entity.Article;

/**
 * Service 接口。
 * 继承 IService<T> 后，MP 会自动提供基础 CRUD 方法（如 save, getById, list 等）。
 */
public interface IArticleService extends IService<Article> {
    /**
     * 获取文章标题（带 Redis 缓存）。
     *
     * @param id 文章 ID
     * @return 文章标题
     */
    String getArticleTitleWithCache(Long id);
}
