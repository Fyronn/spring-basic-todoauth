package com.example.demo.auth;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    private static final String SECRET = "change-me-please-change-me-please-32bytes!";
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    private final long EXP_MS = 1000L * 60 * 60 * 12;

    public String generateToken(String username, Map<String,Object> claim){

        return Jwts.builder().setClaims(claim)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration((new Date(System.currentTimeMillis() + EXP_MS)))
                .signWith(key,SignatureAlgorithm.HS256)
                .compact();

    }

    private Jws<Claims> parseAllClaims(String token){

        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);

    }

    public String extractUsername(String token) {
        return parseAllClaims(token).getBody().getSubject();
    }

    public Boolean isValid(String token , String username){

        try{
            var body = parseAllClaims(token).getBody();
            return username.equals(body.getSubject()) && body.getExpiration().after(new Date());


        } catch (JwtException e) {
            return false;

        }

    }




}
