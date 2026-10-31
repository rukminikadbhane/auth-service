package com.service.auth_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import com.service.auth_service.entity.Role;
import com.service.auth_service.entity.User;
import com.service.auth_service.service.JwtService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;

public class JwtServiceTest {
	private static final String SECRET="dW5pdC10ZXN0LXNlY3JldC1rZXktQUFBQUFBQUFBQUFBQUFBQS0wMQ==";
	 private static final String OTHER_SECRET = "b3RoZXItdGVzdC1zZWNyZXQta2V5LUJCQkJCQkJCQkJCQkJCQkItMDI=";
	
	 private User sampleUser() {
		 User user=new User();
		 user.setEmail("a@b.com");
		 user.setRole(Role.ADMIN);
		 ReflectionTestUtils.setField(user,"id", 7L);
		 return user;
		 
	 }
	 @Test
	 void generateToken_containsEmailRoleAndUserId() {
		 JwtService jwtService=new JwtService(SECRET,3600000L);
		 
		 
		 String token=jwtService.generateToken(sampleUser());
		 Claims claims=jwtService.parse(token);
		 
		 assertEquals("a@b.com", claims.getSubject());
		 assertEquals("ADMIN", claims.get("role",String.class));
		 assertEquals(7L,((Number) claims.get("userId")).longValue());
	 }
	 @Test
	 void parse_tamperedToken_throws() {
		 JwtService jwtService=new JwtService(SECRET,3600000L);
		 String token=jwtService.generateToken(sampleUser());
		 
		 String[] parts=token.split("\\.");
		 char c=parts[2].charAt(10);
		 char changed = (c == 'A')?'B':'A';
		 String tampered=parts[0]+"."+parts[1]+"."+parts[2].substring(0,10)+changed+parts[2].substring(11);
		 
		 assertThrows(JwtException.class,()->jwtService.parse(tampered));
		 
		 
	 }
	 @Test
	 void parse_tokenSignedWithDifferentSecret_throws() {
		 JwtService issuer=new JwtService(OTHER_SECRET, 3600000L);
		 JwtService verifier=new JwtService(SECRET, 3600000L);
		 
		 String token=issuer.generateToken(sampleUser());
		 assertThrows(JwtException.class, ()->verifier.parse(token));
		 
	 }
	 @Test
	 void parse_expiredToken_throws() {
		 JwtService jwtService=new JwtService(SECRET, -1000L);
		 String token=jwtService.generateToken(sampleUser());
		 
		 assertThrows(JwtException.class, ()-> jwtService.parse(token));
	 }
	 @Test
	 void getExpirationSeconds_convertMillisToSeconds() {
		 JwtService jwtService=new JwtService(SECRET,3600000L);
		 
		 assertEquals(3600L, jwtService.getExpirationSeconds());
		 
	 }
	
}
