package com.service.auth_service.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.service.auth_service.dto.RegisterRequest;
import com.service.auth_service.dto.UserResponse;
import com.service.auth_service.entity.Role;
import com.service.auth_service.entity.User;
import com.service.auth_service.exception.EmailAlreadyExistsException;
import com.service.auth_service.repository.UserRepository;

import jakarta.transaction.Transactional;
@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	@Transactional
	public UserResponse register(RegisterRequest request) {
		String email=request.email().trim().toLowerCase();
		if(userRepository.existsByEmail(email)) {
			throw new EmailAlreadyExistsException(email);
		}
		User user=new User();
		user.setEmail(email);
		user.setPassword(passwordEncoder.encode(request.password()));
		user.setRole(Role.USER);
		return UserResponse.from(userRepository.save(user));
		
	}


}
