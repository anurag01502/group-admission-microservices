package com.notification.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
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
	
	
	
	public String generateToken(String idenfier,String role)
	{
		
		return Jwts.builder()
				
				.subject(idenfier)
				.claim("role", role)
				.claim("type", "access")
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+TOKEN_EXIPIRY_TIME_MS))
				
				.signWith(Keys.hmacShaKeyFor(
						
						JWT_SECRET_KEY.getBytes(
								StandardCharsets.UTF_8)
						))
				.compact();
				
	}
	
	public String generateRefreshToken(String idenfier,String role)
	{
		
		return Jwts.builder()
				
				.subject(idenfier)
				.claim("role", role)
				.claim("type", "refresh")
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+REFRESH_TOKEN_EXIPIRY_TIME_MS))
				
				.signWith(Keys.hmacShaKeyFor(
						
						JWT_SECRET_KEY.getBytes(
								StandardCharsets.UTF_8)
						))
				.compact();
				
	}
	
	public Jws<Claims> extractClaims(String token)
	{
		return Jwts.parser().verifyWith(Keys.hmacShaKeyFor
							(JWT_SECRET_KEY
							.getBytes(StandardCharsets
									.UTF_8)))
				
				.build()
				.parseSignedClaims(token);
		
	}
	
	public String extractUsername(String token)
	{
		return Jwts.parser().verifyWith(Keys.hmacShaKeyFor
				(JWT_SECRET_KEY
				.getBytes(StandardCharsets
						.UTF_8)))
	
	.build()
	.parseSignedClaims(token).getPayload().getSubject();
	}
	
	public String extractRole(String token)
	{
		return Jwts.parser().verifyWith(Keys.hmacShaKeyFor
				(JWT_SECRET_KEY
				.getBytes(StandardCharsets
						.UTF_8)))
	
	.build()
	.parseSignedClaims(token).getPayload().get("role",String.class);
	}
	
	public boolean isTokenExpired(String token) {

	    try {
	        Date expiration = extractClaims(token)
	                .getPayload()
	                .getExpiration();

	        return expiration == null || expiration.before(new Date());

	    } catch (ExpiredJwtException e) {
	        return true;
	    }
	}
	
	
	public boolean isValidToken(String token) {

	    try {
	        Claims claims = extractClaims(token).getPayload();

	        return claims.getSubject() != null
	                && claims.getExpiration() != null
	                && "access".equals(claims.get("type", String.class));

	    } catch (JwtException | IllegalArgumentException e) {
	        return false;
	    }
	}

}
