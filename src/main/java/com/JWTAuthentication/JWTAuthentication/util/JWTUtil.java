package com.JWTAuthentication.JWTAuthentication.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTUtil {
    private final String SECRETE="my-super-secrete-key-that-is-long-enough-1234567890!@#";
    private final SecretKey key=Keys.hmacShaKeyFor(SECRETE.getBytes());
    private final long EXPIRATION_TIME=1000*60*60; //1 hour

    public String generateToken(String userName){
        return Jwts.builder()
                .setSubject(userName)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

    }
    public String extractUserName(String token){
        return extractClaims(token).getSubject();

    }
    private Claims extractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public boolean validateToken(String userName, UserDetails userDetails,String token) {
        return  userName.equals(userDetails.getUsername())&& !isTokenExpired(token);

    }
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }
}
