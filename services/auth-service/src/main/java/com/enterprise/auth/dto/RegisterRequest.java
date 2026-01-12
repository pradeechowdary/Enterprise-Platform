package com.enterprise.auth.dto;

/**
 * Request body for user registration.  Contains the desired username,
 * plaintext password and roles.  In a real system roles would be controlled
 * centrally rather than supplied by the caller.
 */
public class RegisterRequest {
    private String username;
    private String password;
    private String roles;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }
}