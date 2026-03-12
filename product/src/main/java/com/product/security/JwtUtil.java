//package com.product.security;
//
//import java.security.Key;
//import java.security.SecureRandom;
//import java.util.Base64;
//import java.util.Date;
//import java.util.List;
//import java.util.function.Function;
//
//import org.springframework.stereotype.Component;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//
//@Component
//public class JwtUtil {
//
//	private static String secretkey;
//
//	JwtUtil() {
//		SecureRandom random = new SecureRandom();
//		byte[] bytes = new byte[32]; // 255 bits
//		random.nextBytes(bytes);
//		secretkey = Base64.getEncoder().encodeToString(bytes);
//	}
//
//	public String generateToken(String username, List<String> roles) {
//
//		return Jwts.builder().setSubject(username).claim("roles", roles)
//				.setIssuedAt(new Date(System.currentTimeMillis()))
//				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 2)) // 2 minutes
//				.signWith(getSignedKey(), SignatureAlgorithm.HS256).compact();
////				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
//	}
//
//	public Key getSignedKey() {
//		byte[] keyBytes = Base64.getDecoder().decode(secretkey);
//		return Keys.hmacShaKeyFor(keyBytes);
//	}
//	
//	
//	public Boolean validToken(String token,String username) {
//		return (extractUsername(token).equals(username) && !isTokenExpired(token));
//	}
//	
//	public String extractUsername(String token) {
//		return extractClaim(token, Claims::getSubject);
//	}
//	
//	public Date extractExpiration(String token) {
//		return extractClaim(token, Claims::getExpiration);
//	}
//	
//	
//	public Boolean isTokenExpired(String token) {
//		return extractExpiration(token).before(new Date());
//	}
//	
//	
//	public List<String> extractRoles(String token) {
//		return extractClaim(token, claims -> claims.get("roles", List.class));
//	}
//
//	public <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
//		final Claims claims = Jwts.parserBuilder().setSigningKey(getSignedKey()).build().parseClaimsJws(token)
//				.getBody();
//		return claimResolver.apply(claims);
//	}
//
//}
