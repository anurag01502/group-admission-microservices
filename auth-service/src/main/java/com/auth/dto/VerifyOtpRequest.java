package com.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class VerifyOtpRequest {
	
	
	@NotBlank(message = "email field cannot be blank" )

	private String email;
	@NotBlank(message = "otp field cannot be blank" )
	private String otp;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	
	

}
