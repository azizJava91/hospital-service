//package com.ms.hospital.jwt;
//
//import com.ms.hospital.entity.Appointment;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.ExpiredJwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import javax.xml.bind.DatatypeConverter;
//import java.time.Instant;
//import java.util.Date;
//import java.util.function.Function;
//
//@Service
//@Slf4j
//public class JWTService {
//
//    @Value("${jwt.secret-key}")
//    private String secretKey;
//    @Value("${register.secret-key}")
//    private String registerSecretKey;
//
//
//
//    @Value("${hospital.issuer.key}")
//    private String issuerKey;
//
//
//    public String generateToken(Appointment user, Long expirationTime) {
//        return Jwts.builder()
//                .subject(user.getPhoneNumber())
//                .claim("userId", user.getId())
//                .claim("userName", user.getName() + " " + user.getSurname())
//                .claim("role", user.getRole())
//                .issuedAt(new Date())
//                .expiration(Date.from(Instant.now().plusSeconds(expirationTime)))
//                .signWith(getSignKey(secretKey))
//                .issuer(issuerKey)
//                .compact();
//    }
//
//
//    public String generateRegisterToken(Appointment user, Long expirationTime) {
//        return Jwts.builder()
//                .claim("userId", user.getId())
//                .claim("type", "REGISTER")
//                .subject("user-registration")
//                .issuedAt(new Date())
//                .expiration(Date.from(Instant.now().plusSeconds(expirationTime)))
//                .signWith(getSignKey(registerSecretKey))
//                .compact();
//    }
//
//
//    public Long extractUserId(String token) {
//        return extractClaim(token, claims -> claims.get("userId", Long.class), secretKey);
//    }
//
//
//
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject, secretKey);
//    }
//
//    public String extractUserRole(String token) {
//        return extractClaim(token, claims -> claims.get("role", String.class), secretKey);
//    }
//
//    public Long extractUserIdFromRegisterToken(String token) {
//        return extractClaim(token, claims -> claims.get("userId", Long.class), registerSecretKey);
//    }
//
//
//
//
//    public boolean isTokenValid(String token) {
//        return isTokenExpired(token, secretKey);
//    }
//
//
//    public boolean isRegisterTokenExpired(String token) {
//        return isTokenExpired(token, registerSecretKey);
//    }
//
//    private boolean isTokenExpired(String token, String key) {
//        try {
//            Date exp = extractClaim(token, Claims::getExpiration, key);
//            return exp.before(new Date());
//        } catch (ExpiredJwtException e) {
//            return true;
//        }
//    }
//
//
//    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver, String key) {
//        Claims claims = Jwts.parser()
//                .verifyWith(getSignKey(key))
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//        return claimsResolver.apply(claims);
//    }
//
//    private SecretKey getSignKey(String hexKey) {
//        byte[] keyBytes = DatatypeConverter.parseHexBinary(hexKey);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//}
//
//
