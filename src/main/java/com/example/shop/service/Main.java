package com.example.shop.service;

import com.example.shop.notification.MessageSender;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.ArrayList;
import java.util.List;

// 4. Кто-то снаружи «собирает» приложение
public class Main {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            OrderService service = context.getBean(OrderService.class);
            MessageSender sender = context.getBean(MessageSender.class);
            service.createOrder("aboba");
            NotificationService notificationService = context.getBean(NotificationService.class);
            notificationService.send(
                    new ArrayList<>(List.of(sender)), "aboba", "abobamessage"
            );
        }
    }
}
