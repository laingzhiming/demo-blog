package com.zhiming.myblog.controller;

import com.zhiming.myblog.entity.Article;
import com.zhiming.myblog.service.IArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleController {
    // 注入接口，Spring 会自动找到 ArticleServiceImpl 实现类
    @Autowired
    private IArticleService articleService;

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
}
