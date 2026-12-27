package com.auth.service;

import org.springframework.stereotype.Service;

import com.auth.dto.CreateAccountRequestDto;
import com.auth.repo.UserRepository;

@Service
public class AuthService {

	
	private final UserRepository userRepository;
	
	public AuthService(UserRepository userRepository)
	{
		this.userRepository=userRepository;
		
	}
	
	
	
	public void createAccountRequestDto(CreateAccountRequestDto createAccount)
	{
		
		Boolean existsByEmail= userRepository.existsByEmail(createAccount.getEmail());
		Boolean existsByUserName  =userRepository.existsByUserName(createAccount.getUserName());
		
		if(existsByEmail|| existsByUserName)
		{
			
			
		}
		
		
		
	}
	
	
	
}
