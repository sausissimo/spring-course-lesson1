package com.example.shop.notification;

// 1. Договорённость: что умеет «отправщик» (интерфейс)
public interface MessageSender {
    void send(String to, String text);
}
