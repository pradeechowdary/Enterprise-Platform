package com.enterprise.auth.model;

import jakarta.persistence.*;

/**
 * Entity representing a user within the authentication domain.  The table holds
 * basic credentials and role information.  Passwords are stored as secure
 * hashes rather than plaintext.  Roles are stored as a comma‑separated string
 * of authority names to simplify the example.
 */
@Entity
@Table(name = "auth_users")
public class AuthUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    /**
     * Comma‑separated list of roles (e.g. "ROLE_USER,ROLE_ADMIN").  In a real
     * system this would be normalised into a join table but is simplified here
     * for brevity.
     */
    @Column(nullable = false)
    private String roles;

    public AuthUser() {
    }

    public AuthUser(String username, String password, String roles) {
        this.username = username;
        this.password = password;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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