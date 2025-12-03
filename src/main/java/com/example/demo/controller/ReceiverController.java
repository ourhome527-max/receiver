package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class ReceiverController {

    private final MessageListener listener;

    public ReceiverController(MessageListener listener) {
        this.listener = listener;
    }

    @GetMapping
    public List<String> getAllMessages() {
        return listener.getMessages();
    }
}
