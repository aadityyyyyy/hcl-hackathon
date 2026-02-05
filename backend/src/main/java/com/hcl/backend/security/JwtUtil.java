package com.hcl.backend.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.Map;
import javax.crypto.SecretKey;

public class JwtUtil {

    private static final String SECRET = "mySuperSecretKeyForJwtGenerationWhichIsVeryLong123456";
    private static final long EXPIRATION_TIME = 1000 * 60 * 5; // 24 hours

    private static final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public static String generateToken(String email, String role) {

        return Jwts.builder()
                .subject(email)
                .claims(Map.of("role", role))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    public static String extractEmail(String token) {

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public static String extractRole(String token) {

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("role", String.class);
    }
}
