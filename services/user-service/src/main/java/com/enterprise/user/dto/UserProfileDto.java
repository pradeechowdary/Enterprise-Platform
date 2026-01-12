package com.enterprise.user.dto;

import com.enterprise.user.model.UserProfile;

import java.time.Instant;

/**
 * Data transfer object for exposing user profile information to clients.  Maps
 * directly from the {@link UserProfile} entity but avoids exposing internal
 * identifiers.
 */
public class UserProfileDto {
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private Instant createdAt;

    public UserProfileDto() {
    }

    public UserProfileDto(UserProfile profile) {
        this.username = profile.getUsername();
        this.firstName = profile.getFirstName();
        this.lastName = profile.getLastName();
        this.email = profile.getEmail();
        this.createdAt = profile.getCreatedAt();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
