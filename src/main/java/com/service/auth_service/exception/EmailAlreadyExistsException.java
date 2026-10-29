package com.service.auth_service.exception;

public class EmailAlreadyExistsException extends RuntimeException {
	public EmailAlreadyExistsException(String email) {
		super("Email alredy registered:"+email);
	}

	

}
