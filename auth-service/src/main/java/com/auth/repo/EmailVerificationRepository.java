package com.auth.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.auth.model.EmailVerifications;

@Repository
public interface EmailVerificationRepository extends JpaRepository< EmailVerifications,Long>{

	
	
	Optional< EmailVerifications> findByEmail(String email);
}
