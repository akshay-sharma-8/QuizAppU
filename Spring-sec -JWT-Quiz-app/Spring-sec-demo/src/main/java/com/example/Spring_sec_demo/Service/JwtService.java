package com.example.Spring_sec_demo.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.cglib.core.internal.Function;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;

@Service
public class JwtService {

    // FIXED SECRET KEY
    private static final String SECRET =
            "mysecretkeymysecretkeymysecretkey123456";

    // GENERATE JWT TOKEN
    public String generatetoken(String username){

        HashMap<String , Object> claims = new HashMap<>();

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // SECRET KEY
    private Key getKey() {

        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // EXTRACT USERNAME
    public String extractUserName(String token) {

        return extractClaim(token, Claims::getSubject);
    }

    // EXTRACT CLAIM
    private <T> T extractClaim(String token,
                               Function<Claims, T> claimResolver) {

        final Claims claims = extractAllClaims(token);

        return claimResolver.apply(claims);
    }

    // EXTRACT ALL CLAIMS
    private Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // VALIDATE TOKEN WITH USER DETAILS
    public boolean validateToken(String token,
                                 UserDetails userDetails) {

        final String userName = extractUserName(token);

        return (userName.equals(userDetails.getUsername())
                && !isTokenExpired(token));
    }

    // CHECK TOKEN EXPIRATION
    private boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    // EXTRACT EXPIRATION
    private Date extractExpiration(String token) {

        return extractClaim(token, Claims::getExpiration);
    }

    // VALIDATE TOKEN
    public void validateToken(String token) {

        Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token);
    }
}