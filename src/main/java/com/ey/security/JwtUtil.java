//package com.ey.security;
// 
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.stereotype.Component;
// 
//import java.security.Key;
//import java.util.Date;
// 
//@Component
//public class JwtUtil {
//    private final String jwtSecret = "ThisIsASecretKeyThatIsAtLeast32CharactersLong";
//    private final long jwtExpirationMs = 86400000;
// 
//    private Key getSigningKey() { 
//        return Keys.hmacShaKeyFor(jwtSecret.getBytes()); 
//    }
// 
//    public String generateToken(String username, String role) {
//        return Jwts.builder()
//                .setSubject(username)
//                .claim("role", role)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
//                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
// 
//    public String extractUsername(String token) {
//        return Jwts.parserBuilder().setSigningKey(getSigningKey()).build()
//                .parseClaimsJws(token).getBody().getSubject();
//    }
// 
//    public String extractRole(String token) {
//        return Jwts.parserBuilder().setSigningKey(getSigningKey()).build()
//                .parseClaimsJws(token).getBody().get("role", String.class);
//    }
// 
//    public Date extractExpiration(String token) {
//        return Jwts.parserBuilder().setSigningKey(getSigningKey()).build()
//                .parseClaimsJws(token).getBody().getExpiration();
//    }
// 
//    public boolean validateToken(String token, org.springframework.security.core.userdetails.UserDetails userDetails) {
//        final String username = extractUsername(token);
//        final Date expiration = extractExpiration(token);
//        return (username.equals(userDetails.getUsername()) && expiration.after(new Date()));
//    }
//}
// 
package com.ey.security;
 
import io.jsonwebtoken.Claims;

import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.io.Decoders;

import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.security.core.GrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;
 
import javax.crypto.SecretKey;

import java.nio.charset.StandardCharsets;

import java.util.*;

import java.util.function.Function;

import java.util.stream.Collectors;
 
@Component

public class JwtUtil {
 
    @Value("${jwt.secret}")

    private String secret;
 
    @Value("${jwt.expiration}")

    private long jwtExpiration; // in ms
 
    //Convert plain text secret into a secure key

    private SecretKey getSigningKey() {

        // If your secret is Base64 encoded, use:

        // byte[] keyBytes = Decoders.BASE64.decode(secret);

        // return Keys.hmacShaKeyFor(keyBytes);
 
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

    }
 
    // ================== Extract Methods ==================

    public String extractUsername(String token) {

        return extractClaim(token, Claims::getSubject);

    }
 
    public List<String> extractAuthorities(String token) {

        Claims claims = extractAllClaims(token);

        return claims.get("authorities", List.class);

    }
 
    public Date extractExpiration(String token) {

        return extractClaim(token, Claims::getExpiration);

    }
 
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {

        final Claims claims = extractAllClaims(token);

        return claimsResolver.apply(claims);

    }
 
    private Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(getSigningKey())

                .build()

                .parseClaimsJws(token)

                .getBody();

    }
 
    private Boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());

    }
 
    // ================== Generate Token ==================

    public String generateToken(UserDetails userDetails) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("authorities", userDetails.getAuthorities()

                .stream()

                .map(GrantedAuthority::getAuthority)

                .collect(Collectors.toList()));

        return createToken(claims, userDetails.getUsername());

    }
 
    private String createToken(Map<String, Object> claims, String subject) {

        return Jwts.builder()

                .setClaims(claims)

                .setSubject(subject) // email/username

                .setIssuedAt(new Date(System.currentTimeMillis()))

                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))

                .signWith(getSigningKey(), SignatureAlgorithm.HS256)

                .compact();

    }
 
    // ================== Validate Token ==================

    public Boolean validateToken(String token, UserDetails userDetails) {

        final String username = extractUsername(token);

        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));

    }

}

 