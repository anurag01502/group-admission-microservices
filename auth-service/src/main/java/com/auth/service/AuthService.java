package com.auth.service;


import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.auth.dto.CreateAccountRequestDto;
import com.auth.dto.LoginRequestDto;
import com.auth.dto.LoginResponse;
import com.auth.exception.CustomRuntimeException;
import com.auth.model.EmailVerifications;
import com.auth.model.User;
import com.auth.repo.EmailVerificationRepository;
import com.auth.repo.UserRepository;
import com.auth.rowmapper.CreateUserRowMapper;

import jakarta.transaction.Transactional;

@Service
public class AuthService {

	
	private final UserRepository userRepository;
	
	private final EmailVerificationRepository emailVerificationRepository;
	
	public AuthService(UserRepository userRepository
			,EmailVerificationRepository emailVerificationRepository)
	{
		this.userRepository=userRepository;
		this.emailVerificationRepository=emailVerificationRepository;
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
		String otp= generateOtp();
		
		EmailVerifications emailVerification =new EmailVerifications();
		
		emailVerification.setEmail(user.getEmail());
		
		//later I'll add encryption
		emailVerification.setOtpHash(otp);
		
		emailVerificationRepository.save(emailVerification);
		
		
		
		return user;
		
	}
	
	
	@Transactional	
	public LoginResponse login(LoginRequestDto loginRequest)
	{
		
		
		User user= userRepository.findByEmailOrUserName(loginRequest.getIdentifier(),
				
				loginRequest.getIdentifier())
				
				
				.orElseThrow(
						() -> new CustomRuntimeException("user does not exist!", HttpStatus.NOT_FOUND));
		
		
		if(user.getIsVerified()==false)
		{
		throw new CustomRuntimeException("Account is not verified please verify you account via otp!", HttpStatus.UNAUTHORIZED);
		}
		
		
		//I'll add bcrypt password encrypter after wards
		if(!user.getPasswordHash().equals(loginRequest.getPassword()))
		{
			throw new CustomRuntimeException("Invalid Password", HttpStatus.UNAUTHORIZED);

		}
		
		LoginResponse loginResponse = new LoginResponse();
		
		loginResponse.setMessage("login Successful!");
		
		//yet to implement security logic
		loginResponse.setToken("dummy");
		return loginResponse;
	}
	
	
	String generateOtp() {

	    SecureRandom random = new SecureRandom();

	    int otp = random.nextInt(1000000);

	    return String.format("%06d", otp);
	}
	
	
	
	@Transactional
	public void requestOtp(String email) {

	    boolean exists = userRepository.existsByEmail(email);

	    if (!exists) {
	        throw new CustomRuntimeException(
	            "Email does not exist!",
	            HttpStatus.NOT_FOUND
	        );
	    }

	    EmailVerifications verification =
	        emailVerificationRepository.findByEmail(email)
	            .orElseThrow(() -> new CustomRuntimeException(
	                "Verification record does not exist!",
	                HttpStatus.NOT_FOUND
	            ));

	    verification.setOtpHash(generateOtp());

	    LocalDateTime now = LocalDateTime.now();

	    verification.setExpiresAt(now.plusMinutes(5));

	    emailVerificationRepository.save(verification);
	}
}
