package com.example.otp_verify.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Bean
	SecurityFilterChain securityChain(HttpSecurity http) throws Exception{
		http.csrf(csrf->csrf.disable()).authorizeHttpRequests(auth->auth.requestMatchers("/register","/verify","/resend").
				permitAll().
				requestMatchers(HttpMethod.GET,"/Employees/**").hasAnyRole("ADMIN","USER").
		     	requestMatchers("/Employees/**")
				.hasRole("ADMIN")
				.anyRequest().authenticated())
		         .httpBasic(Customizer.withDefaults());
		
		
		return http.build();
			
	      	
	}
	@Bean
	UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
		UserDetails admin=User.withUsername("admin").password(passwordEncoder.encode("admin@123")).roles("ADMIN").build();
		UserDetails user=User.withUsername("user").password(passwordEncoder.encode("user@123")).roles("USER").build();
		return new InMemoryUserDetailsManager(admin,user);
	}
		
	

	
	

}
