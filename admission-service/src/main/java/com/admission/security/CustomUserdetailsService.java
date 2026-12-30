package com.admission.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserdetailsService 
implements UserDetailsService
{

	
	@Override
	public UserDetails loadUserByUsername(String identifier) 
	{
		  return org.springframework.security
                .core.userdetails.User.builder().username(identifier)
                .password(null)
                .roles(null)
                .build();
		
	}
	
}
