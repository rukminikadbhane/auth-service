package com.service.auth_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.service.auth_service.dto.LoginRequest;
import com.service.auth_service.dto.LoginResponse;
import com.service.auth_service.dto.RegisterRequest;
import com.service.auth_service.dto.UserResponse;
import com.service.auth_service.service.AuthService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		super();
		this.authService = authService;
	}
	@PostMapping("/register")
	public ResponseEntity<UserResponse>register(@Valid @RequestBody RegisterRequest request){
		return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
	}
	@PostMapping("/login")
	public ResponseEntity<LoginResponse>login(@Valid @RequestBody LoginRequest request){
		return ResponseEntity.ok(authService.login(request));
	}
	

}
