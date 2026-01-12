package com.enterprise.auth.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * Utility component for issuing and validating JSON Web Tokens.  This
 * implementation uses the JJWT library to sign tokens with an HMAC secret.
 */
@Component
public class JwtTokenProvider {

    private final Key key;
    private final long expirationMillis;

    public JwtTokenProvider(@Value("${jwt.secret}") String secret,
                            @Value("${jwt.expiration-ms:3600000}") long expirationMillis) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationMillis = expirationMillis;
    }

    /**
     * Generate a signed JWT for the given subject and roles.  The roles claim
     * includes a comma‑separated list of authorities recognised by Spring
     * Security.
     *
     * @param username the principal's username
     * @param roles    comma‑separated list of roles
     * @return the generated JWT token
     */
    public String generateToken(String username, String roles) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMillis);
        return Jwts.builder()
                .setSubject(username)
                .claim("roles", roles)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    /**
     * Validate the token signature and expiration.  Throws an exception if the
     * token is invalid or expired.
     *
     * @param token the JWT token
     * @return {@code true} if valid
     */
    public boolean validateToken(String token) {
        Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
        return true;
    }

    /**
     * Extract the username (subject) from the token.
     *
     * @param token the JWT
     * @return the subject
     */
    public String getUsername(String token) {
        return getAllClaims(token).getSubject();
    }

    /**
     * Extract the roles claim from the token.
     *
     * @param token the JWT
     * @return comma‑separated list of roles
     */
    public String getRoles(String token) {
        Object roles = getAllClaims(token).get("roles");
        return roles != null ? roles.toString() : "";
    }

    private Claims getAllClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }
}
