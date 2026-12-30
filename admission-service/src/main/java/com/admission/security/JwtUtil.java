package com.admission.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.stereotype.Component;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {
	
	Logger logger = LoggerFactory.getLogger(getClass());
	
	@Value("${jwt.secret.key}")
	private String JWT_SECRET_KEY;

	@Value("${jwt.expiration}")
	private long TOKEN_EXIPIRY_TIME_MS; 
	
	@Value("${jwt.refresh-expiration}")
	private long REFRESH_TOKEN_EXIPIRY_TIME_MS; 
	
	
	public String generateToken(String identifier,String role)
	{
		
		
		return null;
		 
		
	}

}
