package com.notification.service;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthRequestFilter extends OncePerRequestFilter {

    private static final Logger logger =
            LoggerFactory.getLogger(JwtAuthRequestFilter.class);

    private final JwtUtil jwtUtil;

	private final CustomUserdetailsService userDetailsService;
    
    public JwtAuthRequestFilter(
            JwtUtil jwtUtil,
            CustomUserdetailsService userDetailsService) {

        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String header=  request.getHeader("Authorization");
		
		
		if(header!=null && header.startsWith("Bearer "))
		{
		String token = header.substring(7);
		
		
		
			try {
				String username = jwtUtil.extractUsername(token);
				
				if(username!=null
						&& SecurityContextHolder
						.getContext().getAuthentication()==null)
					
				{
					UserDetails userDetails = userDetailsService.loadUserByUsername(username);
					
					if(jwtUtil.isValidToken(token))
					{
						UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
						 = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
						
						SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
					}
					
				}
				
				
			} catch (JwtException | 
					IllegalArgumentException e)  {
				// TODO: handle exception
				
				logger.info("Invalid token {} !",e.getMessage());
				response.setStatus(HttpServletResponse
			    		.SC_UNAUTHORIZED);
				
				return ;
			}
		
		}
		
		filterChain.doFilter(request, response);
	}

}
