package com.example.shop.service;

import com.example.shop.notification.MessageSender;

public class SmsSender implements MessageSender {
    public void send(String to, String text) {
        System.out.println("SMS to " + to + ": " + text);
    }
}
