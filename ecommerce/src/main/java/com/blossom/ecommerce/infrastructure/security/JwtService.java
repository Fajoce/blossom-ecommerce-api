package com.blossom.ecommerce.infrastructure.security;

import com.blossom.ecommerce.domain.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey key =
            Keys.hmacShaKeyFor(
                    "my-secret-key-my-secret-key-my-secret-key-123456"
                            .getBytes()
            );

    public String generateToken(User user){

        return Jwts.builder()
                .subject(user.getEmail())

                .claim("userId", user.getId())
                .claim("role", user.getRole())

                .issuedAt(new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60
                        )
                )
                .signWith(key)
                .compact();
    }
    public Long extractUserId(String token){

        return Long.valueOf(
                Jwts.parser()
                        .verifyWith(key)
                        .build()
                        .parseSignedClaims(token)
                        .getPayload()
                        .get("userId")
                        .toString()
        );

    }
    public String extractRole(String token){

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("role")
                .toString();

    }

    public String extractEmail(
            String token
    ){
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
