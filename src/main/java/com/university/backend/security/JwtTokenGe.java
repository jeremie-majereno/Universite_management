package com.university.backend.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;



@Slf4j
@Component
@RequiredArgsConstructor
public class JwtTokenGe {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value(("${app.jwt.expiration-ms}"))
    private long jwtExpirationMs;


    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }


    public String generatedToken(String email, String userId){
        return buildToken(email,userId);
    }

    private String buildToken(String email,String userId){
        Date now = new Date();
        Date expiration = new Date(now.getTime()+ jwtExpirationMs);

        return Jwts.builder()
                .subject(email)
                .claim("userId",userId)
                .issuedAt(now)
                .expiration(expiration)
                .signWith(getSigningKey())
                .compact();
    }




    public String getUserFromToken( String token){
        return parseClaims(token).getSubject();
    }


    private Claims parseClaims (String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean  validation (String token){
        try {
            parseClaims(token);
            return true;
        }catch (JwtException  e){
            log.warn("Invalid JWT token: {}", e.getMessage());
            return false;
        }
    }
}
