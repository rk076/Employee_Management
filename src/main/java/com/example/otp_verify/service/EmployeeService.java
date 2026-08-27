package com.example.otp_verify.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.otp_verify.entity.Employee;
import com.example.otp_verify.exceptionHandler.UserNotFound;
import com.example.otp_verify.repository.EmployeeRepo;

@Service
public class EmployeeService {
	EmployeeRepo empRepo;

	public EmployeeService(EmployeeRepo empRepo) {
		
		this.empRepo = empRepo;
	}
	
	public String createEmployee(Employee emp) {
		empRepo.save(emp);
		return "Employee data stored in the database Successfully";
		
	}
	
	
 public Object fetchEmployeeById(String email) {
	Optional<Employee> og=empRepo.findByEmail(email);
	if(og.isPresent()) {
		return og.get();
	

}
	else {
		return "Employee is not present with this email id";
	}
}
 
 
	public List<Employee> fetchAllEmployee(){
		return empRepo.findAll();
	}
	public String DeleteEmployeeById(String email) {
		Optional<Employee> og=empRepo.findByEmail(email);
		if(og.isPresent()) {
			empRepo.deleteById(email);
			return "deleted field store with id-"+email;
		}
		
     throw  new UserNotFound("user not found with this email");
		}
	public String updateEmployeeById(String email, Employee emp) {
		Optional<Employee> og=empRepo.findByEmail(email);
		if(og.isPresent()) {
			Employee em=og.get();
		em.setName(emp.getName());
			
			empRepo.save(em);
			return "field got updated";
			
		}
	return "could not able to find the field with provided email-"+email+" so could not able to update anything there";
	}

}