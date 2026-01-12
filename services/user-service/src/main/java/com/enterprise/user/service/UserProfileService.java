package com.enterprise.user.service;

import com.enterprise.user.model.UserProfile;
import com.enterprise.user.repository.UserProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service layer managing {@link UserProfile} entities.  Encapsulates business
 * logic for onboarding and retrieving user profile information.
 */
@Service
public class UserProfileService {
    private final UserProfileRepository repository;

    public UserProfileService(UserProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UserProfile createProfile(UserProfile profile) {
        repository.findByUsername(profile.getUsername()).ifPresent(u -> {
            throw new IllegalArgumentException("Profile already exists for username: " + profile.getUsername());
        });
        return repository.save(profile);
    }

    public Optional<UserProfile> getProfile(String username) {
        return repository.findByUsername(username);
    }
}
