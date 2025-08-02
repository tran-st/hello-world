package com.example.hello.service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    private static final String SECRET = "0123456789abcdef0123456789abcdef";
    private static final long EXPIRATION_MS = 1000 * 60 * 60; // 1 hour
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject((username))
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims getClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException e) {
            throw new IllegalArgumentException("Invalid or expired JWT", e);
        }
    }

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    public String extractUserRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    public boolean isTokenValid (String token, String expectedUsername) {
        try {
            Claims claims = getClaims(token);
            String actualUsername = claims.getSubject();
            Date expiration = claims.getExpiration();

            return expectedUsername.equals(actualUsername) && expiration.after(new Date());
        } catch (IllegalArgumentException e){
            return false;
        }
    }

    public boolean isTokenValid(String token){
        try {
            Claims claims = getClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
