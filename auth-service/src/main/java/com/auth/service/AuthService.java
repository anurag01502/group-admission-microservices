
package com.auth.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.auth.dto.CreateAccountRequestDto;
import com.auth.dto.LoginRequestDto;
import com.auth.dto.LoginResponse;
import com.auth.dto.VerifyOtpRequest;
import com.auth.exception.CustomRuntimeException;
import com.auth.model.EmailVerifications;
import com.auth.model.User;
import com.auth.repo.EmailVerificationRepository;
import com.auth.repo.UserRepository;
import com.auth.rowmapper.CreateUserRowMapper;
import com.auth.security.JwtUtil;

import jakarta.transaction.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final EmailVerificationRepository emailVerificationRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    
    private final SecureRandom random = new SecureRandom();

    public AuthService(UserRepository userRepository,
                       EmailVerificationRepository emailVerificationRepository,
                       PasswordEncoder passwordEncoder
                       ,JwtUtil jwtUtil) {

        this.userRepository = userRepository;
        this.emailVerificationRepository = emailVerificationRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil=jwtUtil;
    }

    @Transactional
    public User createAccountRequestDto(CreateAccountRequestDto createAccountRequest) {

        Boolean existsByEmail =
                userRepository.existsByEmail(createAccountRequest.getEmail());

        Boolean existsByUserName =
                userRepository.existsByUserName(createAccountRequest.getUserName());

        if (existsByEmail) {
            throw new CustomRuntimeException(
                    "User with this email already exists!",
                    HttpStatus.CONFLICT);
        }

        if (existsByUserName) {
            throw new CustomRuntimeException(
                    "User with this username already exists!",
                    HttpStatus.CONFLICT);
        }

        User user = CreateUserRowMapper.toUserModel(createAccountRequest);

        user.setPasswordHash(passwordEncoder.encode(createAccountRequest.getPassword()));
        
        userRepository.save(user);

        String otp = generateOtp();

        EmailVerifications emailVerification = new EmailVerifications();

        emailVerification.setEmail(user.getEmail());
        // Later I'll add OTP hashing
        emailVerification.setOtpHash(otp);
        emailVerification.setExpiresAt(LocalDateTime.now().plusMinutes(5));

        emailVerificationRepository.save(emailVerification);

        return user;
    }

    @Transactional
    public LoginResponse login(LoginRequestDto loginRequest) {

        User user = userRepository.findByEmailOrUserName(
                loginRequest.getIdentifier(),
                loginRequest.getIdentifier())
                .orElseThrow(() -> new CustomRuntimeException(
                        "User does not exist!",
                        HttpStatus.NOT_FOUND));

        if (Boolean.FALSE.equals(user.getIsVerified())) {
            throw new CustomRuntimeException(
                    "Account is not verified. Please verify your account via OTP!",
                    HttpStatus.UNAUTHORIZED);
        }

        // I'll add BCrypt password verification afterwards
        if (!user.getPasswordHash().equals(passwordEncoder.encode(loginRequest.getPassword()))) {
            throw new CustomRuntimeException(
                    "Invalid Password",
                    HttpStatus.UNAUTHORIZED);
        }

        LoginResponse loginResponse = new LoginResponse();

        loginResponse.setMessage("Login successful!");

        // Yet to implement security logic
        loginResponse.setToken(jwtUtil.generateToken(loginRequest.getIdentifier(), loginRequest.getPassword()));

        return loginResponse;
    }

    private String generateOtp() {

        int otp = random.nextInt(1_000_000);

        return String.format("%06d", otp);
    }

    @Transactional
    public void requestOtp(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Email does not exist!",
                        HttpStatus.NOT_FOUND));

        if (Boolean.TRUE.equals(user.getIsVerified())) {
            throw new CustomRuntimeException(
                    "Account is already verified!",
                    HttpStatus.CONFLICT);
        }

        EmailVerifications verification =
                emailVerificationRepository.findByEmail(email)
                        .orElseThrow(() -> new CustomRuntimeException(
                                "Verification record does not exist!",
                                HttpStatus.NOT_FOUND));

        verification.setOtpHash(generateOtp());

        verification.setExpiresAt(
                LocalDateTime.now().plusMinutes(5));

        emailVerificationRepository.save(verification);
    }
    
    
    public void verifyOtp(VerifyOtpRequest verifyOtpRequest)
    {
    	
    	 EmailVerifications  emailVerification= emailVerificationRepository.findByEmail(verifyOtpRequest
    			 .getEmail())
    			.orElseThrow(()-> new CustomRuntimeException("email doesnot exist!", HttpStatus.NOT_FOUND));
    	 
    	 
    	 if (emailVerification.getExpiresAt().isBefore(LocalDateTime.now())) {
    		    throw new CustomRuntimeException(
    		        "OTP has expired request again!",
    		        HttpStatus.BAD_REQUEST
    		    );
    		}
    	 
    	 else if(!emailVerification.getOtpHash().equals(verifyOtpRequest.getOtp()))
    	 {
 		    throw new CustomRuntimeException(
    		        "OTP is incorrect!",
    		        HttpStatus.BAD_REQUEST
    		    );
    		 
    	 }
    	 else if(emailVerification.getOtpHash().equals(verifyOtpRequest.getOtp()))
    			{
    		
    			User user= userRepository.findByEmail(emailVerification.getEmail()) .orElseThrow(() -> new CustomRuntimeException(
                                 "User email does not exist!", HttpStatus.NOT_FOUND));    			
    			user.setIsVerified(true);
    			
    			userRepository.save(user);
    			
    			emailVerificationRepository.delete(emailVerification);
    			

    			}
    	
    }
}
