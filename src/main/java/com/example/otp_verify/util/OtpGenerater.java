package com.example.otp_verify.util;

import java.util.Random;

public class OtpGenerater {
	public static String otpGenerator() {
		Random random=new Random();
	int otp=  100000+random.nextInt(90000);
	return String.valueOf(otp);
		
	}

}
