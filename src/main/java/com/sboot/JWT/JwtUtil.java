package com.sboot.JWT;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.sboot.entity.Role;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtUtil {

	
	private String secret = "zQpKc6nVt9x/A?D(G+KbPeShVmYq3t6w";
	SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	
	public String extractUserName(String token) {
		return extractClaims(token,Claims::getSubject);
	}
//...................
	
	public Date extractExpiration(String token) {
		return extractClaims(token, Claims::getExpiration);
	}
//...................
	
	public <T> T extractClaims(String token, Function<Claims,T> claimsResolver){
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}
//...................
	
	public Claims extractAllClaims(String token) {
		return Jwts.parser().setSigningKey(secret.getBytes()).parseClaimsJws(token).getBody();
	}

//...................
	
	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	
//...................
	
	public String generateToken(String userName,String roleName) {
		System.out.println("generateToken calles with username: "+userName + "and role"+ roleName);
		Map<String, Object> claims = new HashMap<>();
		claims.put("role", roleName);
		return createToken(claims,userName);	
	}
	
//...................
	
	private String createToken(Map<String,Object> claims, String subject) {
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(subject)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + 1000*60*60*10))
				.signWith(SignatureAlgorithm.HS256, key).compact();	
		}
	
//...................
	
	public boolean ValidateToken(String token, UserDetails userDetails) {
		final String userName = extractUserName(token);
		return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
	
	
	
}
