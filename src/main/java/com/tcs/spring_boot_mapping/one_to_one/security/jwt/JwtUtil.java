package com.tcs.spring_boot_mapping.one_to_one.security.jwt;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	 // Secret key must be at least 256 bits (32 bytes) for HS256
    private static final Key SECRET_KEY = Keys.hmacShaKeyFor(
        "my_super_secret_key_1234567890123456".getBytes() // 32+ chars = 256+ bits
    );

	// Generate JWT token
	@SuppressWarnings("deprecation")
	public static String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiration
				.signWith(SignatureAlgorithm.HS256, SECRET_KEY).compact();
	}

	// Validate the token
	public static boolean validateToken(String token, String username) {
		String tokenUsername = extractUsername(token);
		return (tokenUsername.equals(username) && !isTokenExpired(token));
	}

	// Extract username from token
	@SuppressWarnings("deprecation")
	public static String extractUsername(String token) {
		return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody().getSubject();
	}

	// Check if the token is expired
	private static boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	// Extract expiration date from token
	private static Date extractExpiration(String token) {
		return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody().getExpiration();
	}
}
