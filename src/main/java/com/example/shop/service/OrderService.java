package com.example.shop.service;

import com.example.shop.notification.MessageSender;

import com.example.shop.notification.MessageSender;
import org.apache.commons.lang3.StringUtils;

// 3. Сервис НЕ создаёт отправщика, а получает его снаружи через конструктор
public class OrderService {
    private final MessageSender sender;

    public OrderService(MessageSender sender) {
        this.sender = sender;
    }

    public void createOrder(String contact) {
        if (StringUtils.isBlank(contact)) {
            throw new IllegalArgumentException("Контакт не должен быть пустым");
        }
        System.out.println("Заказ создан");
        sender.send(contact, "Ваш заказ создан");
    }
}
