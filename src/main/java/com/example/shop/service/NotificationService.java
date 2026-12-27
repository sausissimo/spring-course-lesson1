package com.example.shop.service;

import com.example.shop.notification.MessageSender;

import java.util.ArrayList;
import java.util.Dictionary;

public class NotificationService {
    public NotificationService() {
    }

    public void send(ArrayList<MessageSender> senders, String to, String text) {
        for (MessageSender sender : senders) sender.send(to, text);
    }
}
