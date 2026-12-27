package com.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
    @GetMapping("/message")
    public String getMessage() {
        return "Hello! My Spring Boot application is successfully deployed on Ubuntu Server using Docker!";
    }
    
    
    @PostMapping("/login")
    public ResponseEntity< String> login() {
        return ResponseEntity.ok( "login!");
    }
    
    @PostMapping("/register")
    public ResponseEntity< String> register() {
        return ResponseEntity.ok( "register!");
     
    }
    
    
    @PostMapping("/verify-registration-otp")
    
    public ResponseEntity< String> verifyOtp() {
        return ResponseEntity.ok( "verify otp!");
     
    }
    
    
    
}