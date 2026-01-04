package com.codewithmosh.store.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.codewithmosh.store.entities.Message;


@RestController
public class MessageController {
    // Define endpoints and methods for handling messages here
    
    @RequestMapping("/hello")
    public Message getMessage() {
        return  new Message("Hello, World!");
    }
}