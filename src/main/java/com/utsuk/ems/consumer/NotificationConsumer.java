package com.utsuk.ems.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.utsuk.ems.config.RabbitMQConfig;

@Component
public class NotificationConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(String message) {

        System.out.println("📥 Notification received");
        System.out.println("📧 Simulated email sent:");
        System.out.println(message);
    }
}
