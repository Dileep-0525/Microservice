package com.vd.util;

import java.security.Key;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

//	private final String SECRET = "mysecretkeymysecretkeymysecretkey";

	@Value("${jwt.secret}")
	private String secret;

//	@Value("${jwt.expiration}")
//	private long expiration;

//	public boolean validateToken(String token) {
//		try {
//			Jwts.parserBuilder()
//		    .setSigningKey(getSigningKey())
//		    .build()
//		    .parseClaimsJws(token);
////			Jwts.parser().verifyWith((SecretKey) getSigningKey()).build().parseSignedClaims(token);
//			return true;
//		} catch (ExpiredJwtException ex) {
//			System.out.println("Token expired");
//			throw new ExpiredJwtException(null, null, "Token expired");
//		} catch (JwtException ex) {
//			System.out.println("Invalid token");
//			throw new JwtException("Invalid token", null);
//		}
//	}
	
	public void validateToken(String token) {
			Jwts.parserBuilder()
		    .setSigningKey(getSigningKey())
		    .build()
		    .parseClaimsJws(token);
	}
	
	
	private Key getSigningKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secret);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	public Claims extractClaims(String token) {

	    return Jwts.parserBuilder()
	            .setSigningKey(
	                    getSigningKey()
	            )
	            .build()
	            .parseClaimsJws(token)
	            .getBody();
	}
	
	public String extractUsername(String token) {

		return Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(secret.getBytes())).build().parseClaimsJws(token)
				.getBody().getSubject();
	}
	
	public Integer getTokenVersion(
	        String token) {
		Claims claims = extractClaims(token);

	    return claims.get(
	            "tokenVersion",
	            Integer.class
	    );
	}
}