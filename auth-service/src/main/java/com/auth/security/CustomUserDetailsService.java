package com.auth.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.auth.exception.CustomRuntimeException;
import com.auth.model.User;
import com.auth.repo.UserRepository;

@Service
public class CustomUserDetailsService
implements UserDetailsService{

    private final UserRepository userRepo;

    
    
    public CustomUserDetailsService(UserRepository 
    		userRepo) {
		super();
		this.userRepo = userRepo;
	}

	
	@Override
	public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		 User user= userRepo.findByEmailOrUserName(identifier, identifier)
				 .orElseThrow(()-> new  CustomRuntimeException("User not Found!",HttpStatus.NOT_FOUND )
						 );
		  return org.springframework.security
                .core.userdetails.User
                .builder()
                .username(user.getEmail())                
                .password(user.getPasswordHash())
                .roles(user.getRole())
                .build();
	}

}
