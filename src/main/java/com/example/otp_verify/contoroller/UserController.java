package com.example.otp_verify.contoroller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.otp_verify.dto.RegisterRequest;
import com.example.otp_verify.dto.VerifyOtpRequest;
import com.example.otp_verify.service.UserService;

@RestController

public class UserController {
	
	UserService userService;
	public UserController(UserService userService) {
		
		this.userService = userService;
	}
	
	@PostMapping("/register")
	public String RegisterRequest(@RequestBody RegisterRequest req) {
		return userService.registerRequest(req);
	}
	@PostMapping("/verify")
public String otpVerification(@RequestBody VerifyOtpRequest req) {
		return userService.otpVerification( req);
	}
	@PostMapping("/resend")
	public String resendOtp(@RequestBody VerifyOtpRequest req) {
		return userService.resendOtp(req);
	}

}
