package com.service.auth_service;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.service.auth_service.dto.LoginRequest;
import com.service.auth_service.dto.LoginResponse;
import com.service.auth_service.entity.Role;
import com.service.auth_service.entity.User;
import com.service.auth_service.exception.InvalidCredentialsException;
import com.service.auth_service.repository.UserRepository;
import com.service.auth_service.service.AuthService;
import com.service.auth_service.service.JwtService;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {
 
	@Mock
	private UserRepository userRepository;
	@Mock
	private PasswordEncoder passwordEncoder;
	@Mock
	private JwtService jwtService;
	@InjectMocks
    private AuthService authService;
	
	@Test
	void login_correctPassword_returnsToken() {
		User user=new User();
		user.setEmail("a@b.com");
		user.setPassword("hashed");
		user.setRole(Role.USER);
		
		when(userRepository.findByEmail("a@b.com")).thenReturn(Optional.of(user));
		when(passwordEncoder.matches("test@1234", "hashed")).thenReturn(true);
		when(jwtService.generateToken(user)).thenReturn("token123");
		
		
		LoginResponse response=authService.login(new LoginRequest("a@b.com","test@1234"));
		
		assertEquals("token123",response.token());
		assertEquals("Bearer", response.tokenType());
	}
	@Test
	void login_wrongPassword_throwsInvalidCredentials() {
		User user=new User();
		user.setEmail("a@b.com");
		user.setPassword("hashed");
		user.setRole(Role.USER);
	
	when(userRepository.findByEmail("a@b.com")).thenReturn(Optional.of(user));
	when(passwordEncoder.matches("wrong12345","hashed")).thenReturn(false);
	
	assertThrows(InvalidCredentialsException.class,()->authService.login(new LoginRequest("a@b.com","wrong12345")));
	}
	
	@Test
	void login_unknownEmail_throwsInvalidCredentials() {
		when(userRepository.findByEmail("none@test.com")).thenReturn(Optional.empty());
		
		assertThrows(InvalidCredentialsException.class,()->authService.login(new LoginRequest("none@test.com","Test@1234")));
	}
	
}


