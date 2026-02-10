package com.zhiming.myblog.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhiming.myblog.entity.Article;
import com.zhiming.myblog.mapper.ArticleMapper;
import com.zhiming.myblog.service.IArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * Service 实现类。
 * 核心点：
 * 1. 加 @Service 注解
 * 2. 继承 ServiceImpl<Mapper, Entity> -> 可直接调用 baseMapper 或 this.save()
 * 3. 实现 IArticleService 接口
 */
@Slf4j
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements IArticleService {
    /**
     * Redis 字符串操作模板。
     */
    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 先查 Redis，未命中再查数据库，并写回缓存。
     */
    @Override
    public String getArticleTitleWithCache(Long id) {
        String redisKey = "article:title:" + id;

        // 1. 先查 Redis
        String title = redisTemplate.opsForValue().get(redisKey);
        if (title != null) {
            log.info(">>>> 🎯 命中 Redis 缓存");
            return "Redis缓存: " + title;
        }

        // 2. Redis 没有，查 MySQL
        // getById 是 ServiceImpl 父类提供的，直接用！
        Article article = this.getById(id);

        if (article != null) {
            log.info(">>>> 🐢 走了 MySQL 数据库");

            // 3. 写入 Redis (设置 30 分钟过期)
            redisTemplate.opsForValue().set(redisKey, article.getTitle(), 30, TimeUnit.MINUTES);

            return "MySQL数据库: " + article.getTitle();
        }

        return "文章不存在";
    }
}
