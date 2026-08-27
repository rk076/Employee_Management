package com.example.otp_verify.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.otp_verify.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, String>{
	Optional<Employee> findByEmail(String email);
	

}
