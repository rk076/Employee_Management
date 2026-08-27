package com.example.otp_verify.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	private final JavaMailSender javaMail;
	public EmailService(JavaMailSender javaMail) {
		super();
		this.javaMail = javaMail;
	}
	public  void sendEmail(String email ,String otp)
	{
		SimpleMailMessage simple=new SimpleMailMessage();
		simple.setTo(email);
		simple.setSubject("OtpVerification");
		simple.setText("Your Otp is"+otp);
		
		javaMail.send(simple);
		
		
	}
	

}
