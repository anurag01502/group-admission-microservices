package com.auth.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.auth.dto.CreateAccountRequestDto;
import com.auth.exception.CustomRuntimeException;
import com.auth.model.User;
import com.auth.repo.UserRepository;
import com.auth.rowmapper.CreateUserRowMapper;

import jakarta.transaction.Transactional;

@Service
public class AuthService {

	
	private final UserRepository userRepository;
	
	public AuthService(UserRepository userRepository)
	{
		this.userRepository=userRepository;
		
	}
	
	
	@Transactional
	public User createAccountRequestDto(CreateAccountRequestDto createAccount)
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
		
		User user =  CreateUserRowMapper.toUserModel(createAccount);
		
		
		userRepository.save(user);
		return user;
		
	}
	
	
	
}
