package com.exams.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/notifications")
public class BaseNotificationController {

    @GetMapping("/message")
    public String getMessage() {
        return "Hello! My Spring Boot application is successfully deployed on Ubuntu Server using Docker!";
    }
}
