package com.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.auth.security.JwtAuthRequestFilter;

@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
public class SecurityConfig {

	
	private final JwtAuthRequestFilter jwtAuthRequestFilter;
	
	public SecurityConfig(JwtAuthRequestFilter jwtAuthRequestFilter)
	{
		super();
		this.jwtAuthRequestFilter=jwtAuthRequestFilter;
	}
	@Bean
    public SecurityFilterChain securityFilterChain( HttpSecurity http)  throws Exception {

        return http

                .csrf( csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.requestMatchers(  "/auth/message",
        	            "/auth/login",
        	            "/auth/register",
        	            "/auth/verify-registration-otp",
        	            "/auth/request-otp").
         		permitAll() .anyRequest().authenticated())
                .sessionManagement(session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS) )
                .addFilterBefore( jwtAuthRequestFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
    @Bean
    PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {

        return config .getAuthenticationManager();
    }
}
