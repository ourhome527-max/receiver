package com.example.demo.controller;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class MessageListener {

    private final List<String> messages = new ArrayList<>();

    @RabbitListener(queues = "demo.queue")
    public void receive(String msg) {
        System.out.println("Received: " + msg);
        messages.add(msg); // 메모리에 저장
    }

    public List<String> getMessages() {
        return messages;
    }
}
