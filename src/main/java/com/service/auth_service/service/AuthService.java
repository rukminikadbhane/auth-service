package com.service.auth_service.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.service.auth_service.dto.LoginRequest;
import com.service.auth_service.dto.LoginResponse;
import com.service.auth_service.dto.RegisterRequest;
import com.service.auth_service.dto.UserResponse;
import com.service.auth_service.entity.Role;
import com.service.auth_service.entity.User;
import com.service.auth_service.exception.EmailAlreadyExistsException;
import com.service.auth_service.exception.InvalidCredentialsException;
import com.service.auth_service.repository.UserRepository;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	
	
	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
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
	
		@Transactional(readOnly =true)
		public LoginResponse login(LoginRequest request) {
			String email=request.email().trim().toLowerCase();
			User user=userRepository.findByEmail(email).orElseThrow(InvalidCredentialsException::new);
			if(!passwordEncoder.matches(request.password(), user.getPassword())) {
				throw new InvalidCredentialsException();
				
			}
			return new LoginResponse(jwtService.generateToken(user),"Bearer", jwtService.getExpirationSeconds());
		}

}
