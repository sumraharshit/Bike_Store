package com.store.bikestore.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import com.store.bikestore.utility.AuthProviderType;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;


@Component
@Slf4j
public class AuthUtil {

	@Value("${jwt.secretKey}")
	private String jwtSecretKey;
	
	private SecretKey getSecretKey() {
		return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
	}
	
	public String generateAccessToken(User user) {
		return Jwts.builder()
				.subject(user.getUsername())
				.claim("userId", user.getId().toString())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000*10*60))
				.signWith(getSecretKey())
				.compact();
				
	}

	public String getUserNameFromToken(String token) {
		Claims claims = Jwts.parser()
						.verifyWith(getSecretKey())
						.build()
						.parseSignedClaims(token)
						.getPayload();
		
		return claims.getSubject();
	}
	
	public AuthProviderType getProviderTypeFromRegistartionId(String registrationId) {
		 switch(registrationId.toLowerCase()) {
		case "google" : return AuthProviderType.GOOGLE;
		
		case "github" : return AuthProviderType.GITHUB;
		default : {
			log.error("OAuth Provider is not supported");
			throw new IllegalArgumentException("OAuth Provider is not supported: " + registrationId);}
		
		}
	}

	public String getProviderIdUsingProviderTyep(OAuth2User oAuth2User, String registrationId) {
		String providerId = switch(registrationId.toLowerCase()) {
      case "google" -> oAuth2User.getAttribute("sub");
		
		case "github" -> oAuth2User.getAttribute("id").toString();
		default -> throw new IllegalArgumentException("OAuth Provider is not supported: " + registrationId);
		};
		if(providerId == null || providerId.isBlank()) {
			throw new IllegalArgumentException(" Cannot get the ProviderId for: " + registrationId);
		}
		
		return providerId;
		}

	public String getUsernameFromOAuth2Provider(OAuth2User oAuth2User, String registrationId,
			String providerId) {
			
		String email = oAuth2User.getAttribute("email");
		if(email!=null && !email.isBlank()) {
			return email;
		}
		
		return switch(registrationId.toLowerCase()) {
		case "google" -> oAuth2User.getAttribute("sub");
		case "github" -> oAuth2User.getAttribute("login");
		
		default -> providerId;
		};
	}
	
}
