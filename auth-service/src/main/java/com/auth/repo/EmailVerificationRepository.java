package com.auth.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.auth.model.EmailVerifications;

@Repository
public interface EmailVerificationRepository extends JpaRepository< EmailVerifications,Long>{

	
	
	
}
