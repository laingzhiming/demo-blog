package com.zhiming.myblog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhiming.myblog.entity.Article;

/**
 * Service 接口
 * 继承 IService<T> 后，MP 会自动送你一套基础的 CRUD 方法（如 save, getById, list 等）
 */
public interface IArticleService extends IService<Article> {
    /**
     * 定义一个业务方法：获取文章内容（带 Redis 缓存）
     * @param id 文章ID
     * @return 标题内容
     */
    String getArticleTitleWithCache(Long id);
}
