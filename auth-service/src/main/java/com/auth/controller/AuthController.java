package com.auth.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.auth.dto.CreateAccountRequestDto;
import com.auth.dto.LoginRequestDto;
import com.auth.dto.LoginResponse;
import com.auth.dto.VerifyOtpRequest;
import com.auth.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthService authService;
	
	Logger logger = LoggerFactory.getLogger(getClass());
	public AuthController(AuthService authService)
	{
		this.authService=authService;
	}
	
    @GetMapping("/message")
    public String getMessage() {
        return "Hello! My Spring Boot application is successfully deployed on Ubuntu Server using Docker!";
    }
    
    
    @PostMapping("/login")
    public ResponseEntity< LoginResponse> login(@RequestBody 
    		
    		@Valid LoginRequestDto loginRequest) {
       
    	
    	return ResponseEntity.status(HttpStatus.ACCEPTED).body(authService.login(loginRequest));
    	
    }
    
    @PostMapping("/register")
    public ResponseEntity< String> register(
    		
    		@Valid @RequestBody CreateAccountRequestDto createAccountRequestDto ) {
    	
    	
    	  authService.createAccountRequestDto(createAccountRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body( "Please Verify the OTP to"
        		+ " Confirm Registration!");
     
    }
    
    //yet to implement
    @PostMapping("/verify-registration-otp")
    public ResponseEntity< String> verifyOtp(@RequestBody VerifyOtpRequest verifyOtpRequest) {
    	
    	authService.verifyOtp(verifyOtpRequest);
        return ResponseEntity.ok( "OTP is Veried now you can login to your account!");
     
    }
    
    
    @PostMapping("/request-otp")
    
    public ResponseEntity< String> requestOtp(@RequestParam String email) {
    	
    	
    	authService.requestOtp(email);
    	
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("otp sent to your email");
     
    }
    
    
}