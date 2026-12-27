package com.example.shop.service;

import com.example.shop.notification.MessageSender;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class AppConfig {
    @Bean
    public MessageSender messageSender() {
        return new EmailSender();
    }
    @Bean
    public NotificationService notificationService() {
        return new NotificationService();
    }
    @Bean
    public OrderService orderService() {
        return new OrderService(messageSender());
    }
}
