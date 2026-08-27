package com.example.otp_verify.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.otp_verify.dto.RegisterRequest;
import com.example.otp_verify.dto.VerifyOtpRequest;
import com.example.otp_verify.entity.User;
import com.example.otp_verify.repository.UserRepo;
import com.example.otp_verify.util.OtpGenerater;

@Service
public class UserService {
	
	  UserRepo userrepo;
	EmailService emailService;
	public UserService(EmailService emailService ,UserRepo userrepo) {
		
		this.emailService = emailService;
		this.userrepo = userrepo;
	}
    

	

	public String registerRequest(RegisterRequest t) {
		
		Optional<User> or=userrepo.findByEmail(t.getEmail());
		if(or.isPresent()) {
			return "User already exist";
		
		}
			User user=new User();
			user.setName(t.getName());
			user.setEmail(t.getEmail());
			user.setPassword(t.getPassword());
			user.setRole("dev");
			user.setVerified(false);
			user.setOtpExpairyTime(LocalDateTime.now().plusMinutes(15));
			String otp=OtpGenerater.otpGenerator();
			user.setOtp(otp);
			
		 userrepo.save(user);
		 emailService.sendEmail( t.getEmail(), otp);
		 return "email sent";
		
	}
	public String otpVerification(VerifyOtpRequest req) {
		   Optional<User> ob=userrepo.findByEmail(req.getEmail());
		   if(ob.isPresent()) {
			   User us=ob.get();
			   if(LocalDateTime.now().isAfter(us.getOtpExpairyTime())){
				   return "Otp expired ,Please Generate again";
				   
			   }
			   if(req.getOtp().equals(us.getOtp())){
				   us.setOtp(null);
				   us.setVerified(true);
				   userrepo.save(us);
				   return "Otp Verified";
				   
			   }
			   else {
				   return "Otp Mismatched";
			   }
			   
		   }
		   return "could not found user with this email";	}
	public String resendOtp(VerifyOtpRequest req)
	{
		Optional<User> ob=userrepo.findByEmail(req.getEmail());
		if(ob.isPresent()) {
			User use=ob.get();
			 String ot=OtpGenerater.otpGenerator();
			 use.setOtpExpairyTime(LocalDateTime.now().plusMinutes(15));
			 use.setOtp(ot);
			
			 use.setVerified(false);
			 userrepo.save(use);
			 emailService.sendEmail(req.getEmail(),ot);
			 
				return "email sent";
			}
		return "Invalid credential";
		}
	}

