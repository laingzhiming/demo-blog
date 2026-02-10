package com.zhiming.myblog.controller;

import com.zhiming.myblog.config.RabbitConfig;
import com.zhiming.myblog.entity.Article;
import com.zhiming.myblog.service.IArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 文章相关接口控制器：提供查询、新增、点赞等演示接口。
 */
@Slf4j
@RestController
@RequestMapping("/article")
public class ArticleController {
    // 注入接口，Spring 会自动找到 ArticleServiceImpl 实现类
    @Autowired
    private IArticleService articleService;

    // RabbitMQ 消息发送模板
    @Autowired
    private RabbitTemplate rabbitTemplate; // 👈 自动注入发送工具

    /**
     * 测试 1：查询（走我们在 Service 里写的缓存逻辑）
     */
    @GetMapping("/{id}")
    public String get(@PathVariable Long id) {
        return articleService.getArticleTitleWithCache(id);
    }

    /**
     * 测试 2：新增（直接调用 MP 送的 save 方法）
     * 只需要传 JSON: {"title": "新文章", "content": "内容"}
     */
    @PostMapping("/add")
    public String add(@RequestBody Article article) {
        // save 方法是 IService 父接口提供的，一行代码都不用自己写
        boolean success = articleService.save(article);
        return success ? "发布成功 ID: " + article.getId() : "发布失败";
    }

    /**
     * 点赞接口：发送一条消息到 RabbitMQ。
     */
    @PostMapping("/like/{id}")
    public String likeArticle(@PathVariable Long id) {
        log.info(">>>> 收到点赞请求，文章ID: {}", id);

        // 模拟点赞逻辑...
        String message = "用户点赞了文章：" + id;

        // 发送到 RabbitMQ
        rabbitTemplate.convertAndSend(
                RabbitConfig.BLOG_EXCHANGE,
                RabbitConfig.BLOG_ROUTING_KEY,
                message
        );

        return "点赞成功，感谢支持！";
    }
}
