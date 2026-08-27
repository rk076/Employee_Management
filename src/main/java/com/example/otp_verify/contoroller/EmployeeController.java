package com.example.otp_verify.contoroller;



import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.otp_verify.entity.Employee;
import com.example.otp_verify.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Employees")
public class EmployeeController {
	EmployeeService empService;

	public EmployeeController(EmployeeService empService) {
	
		this.empService = empService;
	}
	
	@PostMapping("/inserts")
	public String createEmployee(@RequestBody Employee emp) {
		return empService.createEmployee(emp);
	}
	@GetMapping("/{email}")
	public Object fetchEmployeeById(@PathVariable String email) {
		return empService.fetchEmployeeById(email);
	}
	
	@GetMapping
	public List<Employee> fetchAllEmployee()
	{
		return empService.fetchAllEmployee();
	}
	@DeleteMapping("/{email}")
	
	public String DeleteEmployeeById(@PathVariable String email) {
		 return empService.DeleteEmployeeById(email);
	}
	@PutMapping("/{email}")
	public String updateEmployeeById(@Valid @PathVariable String email,@RequestBody Employee em) {
		return empService.updateEmployeeById(email,em);
	}
	

}
