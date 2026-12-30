package com.auth.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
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
	
	public String generateToken(String identifier
			,String role)
	{
		
		
		return Jwts
				.builder()
				.subject(identifier)
				.claim("role", role)
				.claim("type", "access")
				.issuedAt(new Date())
				.expiration(new 
						
						Date(
								
							System.currentTimeMillis()
							+TOKEN_EXIPIRY_TIME_MS))
				
				.signWith(Keys
						.hmacShaKeyFor(
				JWT_SECRET_KEY.getBytes(
						StandardCharsets.UTF_8)	
				
								)
						)
				.compact();
		
	}
	
	public String generateRefreshToken(String identifier,String role)
	{
		
		
		return Jwts
				.builder()
				.subject(identifier)
				.claim("role", role)
				.claim("type", "refresh")
				.issuedAt(new Date())
				.expiration(new 
						
						Date(
								
							System.currentTimeMillis()
							+REFRESH_TOKEN_EXIPIRY_TIME_MS))
				
				.signWith(Keys
						.hmacShaKeyFor(
				JWT_SECRET_KEY.getBytes(
						StandardCharsets.UTF_8)	
				
								)
						)
				.compact();
		
	}
	
	public Boolean validateToken(String token, String username)
	{
		try
		{
		var claims = Jwts.parser()
				.verifyWith(
				
				Keys.hmacShaKeyFor(
				JWT_SECRET_KEY.getBytes(
						StandardCharsets
						.UTF_8)		
						))
				.build()
				.parseSignedClaims(token)
				.getPayload();
			String type =
					claims.get("type",String.class);
			
			String tokenUsername = 
					claims.getSubject();
			
			return "access"
					.equals(type)
					
					&& username.equals(tokenUsername);
			
		
		}
		catch(JwtException | IllegalArgumentException e)
		{
            logger.warn(
                    "Invalid access token: {}",
                    e.getMessage()
            );

            return false;
		}
		
	}
	
	public Boolean validateRefreshToken(String token, String username)
	{
		
		
		try
		{
		var claims = Jwts.parser()
				.verifyWith(
				
				Keys.hmacShaKeyFor(
				JWT_SECRET_KEY.getBytes(
						StandardCharsets
						.UTF_8)		
						))
				.build()
				.parseSignedClaims(token)
				.getPayload();
			String type =
					claims.get("type",String.class);
			
			String tokenUsername = 
					claims.getSubject();
			
			return "refresh"
					.equals(type)
					
					&& username.equals(tokenUsername);
			
		
		}
		catch(JwtException | IllegalArgumentException e)
		{
            logger.warn(
                    "Invalid access token: {}",
                    e.getMessage()
            );

            return false;
		}
		
	}
	

	
	

	public String extractRole(String token)
	{
		
		 return Jwts
				.parser()
				.verifyWith(
						
						Keys.hmacShaKeyFor
						(JWT_SECRET_KEY
						.getBytes(StandardCharsets
								.UTF_8))
						)
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.get("role",String.class)
				;
		

	}
	
	public String extractUsername(String token)
	{
		
		
		 return Jwts
					.parser()
					.verifyWith(
							
							Keys.hmacShaKeyFor
							(JWT_SECRET_KEY
							.getBytes(StandardCharsets
									.UTF_8))
							)
					.build()
					.parseSignedClaims(token)
					.getPayload()
					.getSubject()
					;
		
	}
	
	

	
	 
}
