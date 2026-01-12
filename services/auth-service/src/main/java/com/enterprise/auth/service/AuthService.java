package com.enterprise.auth.service;

import com.enterprise.auth.dto.AuthResponse;
import com.enterprise.auth.dto.LoginRequest;
import com.enterprise.auth.dto.RegisterRequest;
import com.enterprise.auth.model.AuthUser;
import com.enterprise.auth.repository.AuthUserRepository;
import com.enterprise.auth.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Core authentication service.  Handles new user registration, credential
 * validation and token issuance.  Uses a {@link PasswordEncoder} to hash
 * passwords and {@link JwtTokenProvider} to sign tokens.
 */
@Service
public class AuthService {
    private final AuthUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthService(AuthUserRepository repository, PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    /**
     * Register a new user.  Fails if the username already exists.
     *
     * @param request registration details
     * @return authentication response containing the issued JWT
     */
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        repository.findByUsername(request.getUsername()).ifPresent(u -> {
            throw new IllegalArgumentException("User already exists");
        });
        String encoded = passwordEncoder.encode(request.getPassword());
        AuthUser user = new AuthUser(request.getUsername(), encoded, request.getRoles());
        repository.save(user);
        String token = tokenProvider.generateToken(user.getUsername(), user.getRoles());
        return new AuthResponse(token);
    }

    /**
     * Authenticate an existing user.
     *
     * @param request login credentials
     * @return authentication response containing the issued JWT
     */
    public AuthResponse login(LoginRequest request) {
        AuthUser user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String token = tokenProvider.generateToken(user.getUsername(), user.getRoles());
        return new AuthResponse(token);
    }
}
