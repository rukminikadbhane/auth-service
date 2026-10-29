package com.service.auth_service.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ProblemDetail handleDuplicate(EmailAlreadyExistsException ex) {
		ProblemDetail  pd=ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
		pd.setTitle("Email already registered");
		return pd;
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
		Map<String, String>errors=new LinkedHashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(e->errors.put(e.getField(), e.getDefaultMessage()));
		ProblemDetail pd=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed");
		pd.setTitle("Invalid request");
		pd.setProperty("errors",errors);
		return pd;
	}
	 @ExceptionHandler(InvalidCredentialsException.class)
	    public ProblemDetail handleInvalidCredentials(InvalidCredentialsException ex) {
	        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, ex.getMessage());
	        pd.setTitle("Authentication failed");
	        return pd;
	    }
	
	
}
