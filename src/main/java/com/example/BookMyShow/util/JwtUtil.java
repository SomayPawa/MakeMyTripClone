package com.example.BookMyShow.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    //private final String SECRET = "somaylalpawa234567890";
    private static final String SECRET = "mySuperSecretKeyForJwtAuthentication1234567890";
    private final long EXPIRATION = 1000 * 60 * 15; // 15 minutes expiration

    private Key getSignKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // generate token
    public String generateToken(String email , String role){

        return Jwts.builder()
                .setSubject(email)
                .claim("role",role) // extra data
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact(); // convert everything into jwt token
    }

    // extract email
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    // validate token
    public boolean validateToken(String token, String email) {
        final String extractedEmail = extractUsername(token);
        return extractedEmail.equals(email) && !isTokenExpired(token);
    }

    // check expiry
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    // extract claim
    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


}
