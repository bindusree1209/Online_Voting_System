package com.example.onlinevotingsystem.service;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import com.example.onlinevotingsystem.entity.Voter;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtTokenService {

    // Secure Secret Key (>= 256 bit)
    private static final String SECRET_KEY = "MySuperSecretKeyForJwtToken1234567890MySuperSecretKeyForJwt";
    private static final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // Token Expiration (1 hour)
    private static final long EXPIRATION_TIME_MS = 60 * 60 * 1000;

    
    public String generateToken(Voter voter) {
        return Jwts.builder()
                .setSubject(voter.getEmail())
                .claim("id", voter.getId())
                .claim("isAdmin", voter.isAdmin())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME_MS))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Extract voter info from JWT
    public Voter getVoterFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            Voter voter = new Voter();
            voter.setEmail(claims.getSubject());
            voter.setAdmin(claims.get("isAdmin", Boolean.class));
            return voter;

        } catch (JwtException e) {
            System.err.println("Invalid JWT token: " + e.getMessage());
            return null;
        }
    }

    // ✅ Validate token
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            System.err.println("Token validation failed: " + e.getMessage());
            return false;
        }
    }
}
