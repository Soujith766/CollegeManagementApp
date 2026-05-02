package com.CollegeManagementApp.service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.repo.IUserRepo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenService {

	
	private static final Logger logger=LoggerFactory.getLogger(JwtTokenService.class);
	
	@Autowired
	private IUserRepo userRepo;

	private String secretKey;
	
	public JwtTokenService() {
		this.secretKey = getTheSecretKey();
	}
	
	private String getTheSecretKey() {
		logger.info("Generate a new secret key");
		try {
			KeyGenerator key = KeyGenerator.getInstance("HmacSHA256");
			SecretKey secret = key.generateKey();
			logger.info("Secret key generated");
			return Base64.getEncoder().encodeToString(secret.getEncoded());
		}catch(Exception e) {
			logger.error("Error in generating secret key");
			throw new RuntimeException("Errot generating secret key");
		}
	}

	public String generateToken(String username) {
		logger.info("Generating token for user "+username);
		String role = userRepo.findRoleByUSerName(username);
		
		Map<String,Object> claims=new HashMap<>();
		claims.put("role",role);//add role info as claims in token 
		
		String token=Jwts.builder()
				.setClaims(claims)
				.setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24))
                 .signWith(getKey(),SignatureAlgorithm.HS256).compact();
		        logger.info("Token successfully generated for user"+username);
		        return token;
			
	}

	private Key getKey() {
	byte[] b = Decoders.BASE64.decode(secretKey);
	return Keys.hmacShaKeyFor(b);
	}
	
	public String extractUserName(String token) {
		logger.info("Extracting user name from the token" );
		return extractClaim(token, Claims::getSubject);
	}

	public String extractUserRole(String token) {
		logger.info("Extracting user role from the token");
		return extractClaim(token, claims->claims.get("role", String.class));
	}
	
	private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
		final Claims claims = extractAllClaims(token);//extracting all claims from token
		return claimResolver.apply(claims);
	}

	private Claims extractAllClaims(String token) {
		logger.info("Extracting all claims");
		
		return Jwts.parser()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token)
				.getBody();			
	}
	
	public boolean tokenValidation(String token,UserDetails userDetails) {
		logger.info("Token validation for :",userDetails.getUsername());
		String username = extractUserName(token);
		boolean validation=(username.equals(userDetails.getUsername()) && !isTokenExpired( token));
		if(validation)
			logger.info("Token successfully validated for user " +username);
		else 
			logger.warn("Token validation failed for user "+userDetails.getUsername());
	
		return validation;
	}

	private boolean isTokenExpired(String token) {
		logger.info("Checking if token is expired");
		return extractExpiration(token).before(new Date());
	}

	private Date extractExpiration(String token) {
		logger.info("Extracting expiration date from token");
		return extractClaim(token, Claims::getExpiration);
	}
}


