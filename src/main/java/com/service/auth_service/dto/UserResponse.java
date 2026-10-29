package com.service.auth_service.dto;

import java.time.Instant;

import com.service.auth_service.entity.Role;
import com.service.auth_service.entity.User;

public record UserResponse(
		Long id,
		String email, 
		Role role,
		Instant createdAt) {
	
public static UserResponse from(User u) {
		return new UserResponse(u.getId(), u.getEmail(), u.getRole(), u.getCreateAt());
	}

}
