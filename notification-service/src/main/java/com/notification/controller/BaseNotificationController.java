package com.notification.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping("/notifications")
@RestController
public class BaseNotificationController {

    @GetMapping("/message")
    public String getMessage() {
        return "Hello! My Spring Boot application is successfully deployed on Ubuntu Server using Docker!";
    }
}
