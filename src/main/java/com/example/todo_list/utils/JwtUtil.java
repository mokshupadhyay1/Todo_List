package com.example.todo_list.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET =
            "monu_secret_key_monu_secret_key_123456";



    private SecretKey getSigningKey() {

        return Keys.hmacShaKeyFor(SECRET.getBytes());

    }



    // GENERATE TOKEN
    public String generateToken(String userId) {

        return Jwts.builder()

                .setSubject(userId)

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(System.currentTimeMillis() + 86400000))

                .signWith(getSigningKey(), SignatureAlgorithm.HS256)

                .compact();

    }



    // EXTRACT USERID
    public String extractUserId(String token) {

        Claims claims = Jwts.parserBuilder()

                .setSigningKey(getSigningKey())

                .build()

                .parseClaimsJws(token)

                .getBody();

        return claims.getSubject();

    }

}
