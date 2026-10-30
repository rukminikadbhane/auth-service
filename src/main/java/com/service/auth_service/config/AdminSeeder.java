package com.service.auth_service.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.service.auth_service.entity.Role;
import com.service.auth_service.entity.User;
import com.service.auth_service.repository.UserRepository;

@Component
public class AdminSeeder  implements CommandLineRunner{
	 private static final Logger log=LoggerFactory.getLogger(AdminSeeder.class);
	 private final UserRepository userRepository;
	 private final PasswordEncoder passwordEncoder;
	 private final String adminEmail;
	 private final String adminPassword;
	 
	 public AdminSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder,  @Value("${admin.email:}")String adminEmail,
			 @Value("${admin.password:}")String adminPassword) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.adminEmail = adminEmail;
		this.adminPassword = adminPassword;
	 }
	 @Override
	 public void run(String [] args) {
		 if(adminEmail.isBlank() || adminPassword.isBlank()) {
			 log.info("Admin seeding skipped:ADMIN_EMAIL or ADMIN_PASSWORD not set");
			 return;
		 }
		 String email=adminEmail.trim().toLowerCase();
		 if(userRepository.existsByEmail(email)) {
			 log.info("Admin user alredy exists");
			 return;
		 }
		 User admin=new User();
		 admin.setEmail(email);
		 admin.setPassword(passwordEncoder.encode(adminPassword));
		 admin.setRole(Role.ADMIN);
		 userRepository.save(admin);
		 log.info("Admin user created");
	 }
	 
	 
	 
	

	

}
