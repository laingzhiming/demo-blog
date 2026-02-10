package com.zhiming.myblog.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 相关配置：队列、交换机与绑定关系。
 */
@Configuration
public class RabbitConfig {

    // 1. 定义队列名
    public static final String BLOG_QUEUE = "blog.article.queue";
    // 2. 定义交换机名
    public static final String BLOG_EXCHANGE = "blog.article.exchange";
    // 3. 定义路由键
    public static final String BLOG_ROUTING_KEY = "blog.article.key";

    /**
     * 定义并注册队列。
     */
    @Bean
    public Queue blogQueue() {
        return new Queue(BLOG_QUEUE, true); // true 表示持久化
    }

    /**
     * 定义直连交换机。
     */
    @Bean
    public DirectExchange blogExchange() {
        return new DirectExchange(BLOG_EXCHANGE);
    }

    /**
     * 绑定队列与交换机，并指定路由键。
     */
    @Bean
    public Binding blogBinding(Queue blogQueue, DirectExchange blogExchange) {
        return BindingBuilder.bind(blogQueue).to(blogExchange).with(BLOG_ROUTING_KEY);
    }
}
