package com.example.shop.service;

import com.example.shop.notification.MessageSender;

// 2. Две разные реализации
public class EmailSender implements MessageSender {
    public void send(String to, String text) {
        System.out.println("Email to " + to + ": " + text);
    }
}
