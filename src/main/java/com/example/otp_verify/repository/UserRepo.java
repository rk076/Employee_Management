package com.example.otp_verify.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.otp_verify.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	Optional<User> findByEmail(String email);

}
