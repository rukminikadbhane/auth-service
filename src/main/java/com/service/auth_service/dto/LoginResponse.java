package com.service.auth_service.dto;

public record LoginResponse( String token, String tokenType , long expiresInSeconds) {

}
