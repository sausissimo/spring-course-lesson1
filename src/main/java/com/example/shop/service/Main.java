package com.example.shop.service;

import com.example.shop.notification.MessageSender;

// 4. Кто-то снаружи «собирает» приложение
public class Main {
    public static void main(String[] args) {
        MessageSender sender = new EmailSender();          // выбор в одном месте
        OrderService service = new OrderService(sender); // «принесли» зависимость
        service.createOrder("+996 555 00 00 00");
    }
}
