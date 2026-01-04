package com.codewithmosh.store.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    @Value("${spring.jwt.secret}")
    private String secret;

    public String generateToken(String email) {
        // Token generation logic goes here

        final long jwtExpirationInMillis = 86400; // 10 hours
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationInMillis))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();

    }

    public boolean validateToken(String token) {
        // Token validation logic goes here

        try {
            var claims = getClaims(token);
            return claims.getExpiration().after(new Date());

        } catch (JwtException ex) {
            return false;

        }
    }

    private Claims getClaims(String token) {
       return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .build().parseSignedClaims(token)
                .getPayload();
        
    }

    public String getEmailFromToken(String token) {
        // Extract email from token logic goes here

      return  getClaims(token).getSubject();
    }

}
