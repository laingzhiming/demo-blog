package com.zhiming.myblog.listener;

import com.zhiming.myblog.config.RabbitConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * RabbitMQ 消息监听器：消费点赞等异步事件。
 */
@Component
@Slf4j
public class BlogMessageListener {

    /**
     * 监听队列，一旦有消息进来就会触发这个方法。
     */
    @RabbitListener(queues = RabbitConfig.BLOG_QUEUE)
    public void receiveMessage(String msg) {
        log.info(">>>> 🔔 收到 RabbitMQ 消息: {}", msg);

        // 这里可以写：给作者发系统通知、统计点赞数、异步更新数据库等
        try {
            Thread.sleep(2000); // 模拟耗时操作
            log.info(">>>> ✅ 异步任务处理完成");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
