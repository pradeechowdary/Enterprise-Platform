package com.enterprise.auth.dto;

/**
 * Response returned after a successful authentication or registration.  Contains
 * the JWT token to be used for subsequent calls to protected services.
 */
public class AuthResponse {
    private String token;

    public AuthResponse() {
    }

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}