package com.example.demo.ecommerence.jwtutil;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

	private String secret = "mysecretkeymysecretkeymysecretkey123"; // ≥ 32 chars ✅

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // 🔐 Generate Token
    public String generateToken(String userNamee) {

        return Jwts.builder()
                .setSubject(userNamee)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 🔍 Extract Username
    public String extractUsername(String token) {

        return extractClaims(token).getSubject();
    }

    // 🔍 Extract Claims
    private Claims extractClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ✅ Validate Token
    public boolean isTokenValid(String token, String userNamee) {

        return (userNamee.equals(extractUsername(token)) && !isTokenExpired(token));
    }

    // ⏰ Check Expiry
    private boolean isTokenExpired(String token) {

        return extractClaims(token).getExpiration().before(new Date());
    }
}

/*@Component
public class JWTUtil {
	
	private String secret ="USER123Secrett";
	
	public String generateToken(String userNamee) {
		
		// Generate token
		return Jwts.builder()
				.setSubject(userNamee)
				.setIssuedAt(new Date())
		        .signWith(SignatureAlgorithm.HS256, secret)
		        .compact();
		
	}
	
	
	 // Extract username 
	public String extractUserNmae(String token) {
		
		return Jwts.Parser()
				.setSignKey(secret)
				.parseClaimsJWS(token)
				.getBody()
				.getSubject();
	}

}*/
