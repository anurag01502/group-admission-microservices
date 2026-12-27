package com.auth.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "email_verifications")
public class EmailVerifications {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
    
    @Column(name = "email", nullable = false, unique = true)
    private String  email;
    
    @Column(name ="otp_hash")
    private String otpHash ;
    
    @Column(name ="created_at", updatable = false)
    private LocalDateTime createdAt ;
    
    @Column(name="expires_at")
    private LocalDateTime expiresAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getOtpHash() {
		return otpHash;
	}

	public void setOtpHash(String otpHash) {
		this.otpHash = otpHash;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(LocalDateTime expiresAt) {
		this.expiresAt = expiresAt;
	}
	@PrePersist
	protected void onCreate() {
	    createdAt = LocalDateTime.now();
	    expiresAt = LocalDateTime.now();
	}

	@PreUpdate
	protected void onUpdate() {
		expiresAt = LocalDateTime.now();
	}
    

}
