package com.autoxpor.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

/**
 * JWT issuing and parsing. Two token types are emitted:
 *  - access  (type=access,  2h)
 *  - refresh (type=refresh, 7d)
 * M1 keeps refresh stateless (a JWT) so no Redis round-trip is required;
 * a Redis-backed revocation store can replace this later.
 */
@Slf4j
@Service
public class JwtService {

    public static final String CLAIM_UID = "uid";
    public static final String CLAIM_EMAIL = "email";
    public static final String CLAIM_ROLES = "roles";
    public static final String CLAIM_TYPE = "type";
    public static final String TYPE_ACCESS = "access";
    public static final String TYPE_REFRESH = "refresh";

    private final SecretKey key;
    private final long accessTtlMillis;
    private final long refreshTtlMillis;
    private final String issuer;

    public JwtService(@Value("${autoxpor.jwt.secret}") String secret,
                      @Value("${autoxpor.jwt.access-ttl-minutes:120}") long accessTtlMinutes,
                      @Value("${autoxpor.jwt.refresh-ttl-days:7}") long refreshTtlDays,
                      @Value("${autoxpor.jwt.issuer:autoxpor}") String issuer) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTtlMillis = accessTtlMinutes * 60_000L;
        this.refreshTtlMillis = refreshTtlDays * 86_400_000L;
        this.issuer = issuer;
    }

    public String createAccessToken(Long uid, String email, List<String> roles) {
        Date now = new Date();
        return Jwts.builder()
                .setIssuer(issuer)
                .setSubject(String.valueOf(uid))
                .claim(CLAIM_UID, uid)
                .claim(CLAIM_EMAIL, email)
                .claim(CLAIM_ROLES, roles)
                .claim(CLAIM_TYPE, TYPE_ACCESS)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + accessTtlMillis))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String createRefreshToken(Long uid, String email) {
        Date now = new Date();
        return Jwts.builder()
                .setIssuer(issuer)
                .setSubject(String.valueOf(uid))
                .claim(CLAIM_UID, uid)
                .claim(CLAIM_EMAIL, email)
                .claim(CLAIM_TYPE, TYPE_REFRESH)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + refreshTtlMillis))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /** Parse + verify signature. Throws JwtException on invalid/expired token. */
    public Claims parse(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .requireIssuer(issuer)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isExpired(Claims claims) {
        return claims.getExpiration() == null || claims.getExpiration().before(new Date());
    }
}
