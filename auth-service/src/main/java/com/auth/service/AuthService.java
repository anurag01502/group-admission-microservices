package com.auth.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.auth.dto.CreateAccountRequestDto;
import com.auth.exception.CustomRuntimeException;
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
		
		if(existsByEmail)
		{
			throw new CustomRuntimeException("User with this email already exists!", HttpStatus.CONFLICT);
			
		}
		
		if(existsByUserName)
		{
			throw new CustomRuntimeException("User with this username already exists!", HttpStatus.CONFLICT);

		}
		
		
		
	}
	
	
	
}
