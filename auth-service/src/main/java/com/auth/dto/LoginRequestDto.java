package com.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDto {

	@NotBlank(message = "identifier field cannot be blank" )

	private String identifier;
	@NotBlank(message = "password field cannot be blank" )
	private String password;
	public String getIdentifier() {
		return identifier;
	}
	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
