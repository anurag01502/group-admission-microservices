package com.auth.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
	
	
	@Value("${}")
	private String JWT_SECRET_KEY;

	@Value("${}")
	private long TOKEN_EXIPIRY_TIME_MS; 
	
	public String generateToken(String email)
	{
		
		
		return null;
		
	}
	
	public Boolean validateToken(String token, String username)
	{
		
		
		return null;
		
	}
	
	public Boolean isTokenExpired(String token)
	{
	
		
		return null;
	}
	
	public String extractClaims(String token)
	{
	
		
		return null;
	}

	public String extractRole(String token)
	{
	
		
		return null;
	}
	
	public String extractUsername(String token)
	{
		
		
		return null;
		
	}
}
