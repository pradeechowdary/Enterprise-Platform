package com.enterprise.user.controller;

import com.enterprise.user.dto.UserProfileDto;
import com.enterprise.user.model.UserProfile;
import com.enterprise.user.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

/**
 * REST controller for user profile management.  Allows the currently
 * authenticated user to view their own profile and administrators to look up
 * other users.  Profiles can also be created via POST for onboarding.
 */
@RestController
@RequestMapping("/api/users")
@Tag(name = "User Profiles", description = "Endpoints for onboarding and viewing user profiles")
public class UserProfileController {
    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @PostMapping
    @Operation(summary = "Create a user profile", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<UserProfileDto> createProfile(@RequestBody UserProfileDto dto) {
        UserProfile profile = new UserProfile(dto.getUsername(), dto.getFirstName(), dto.getLastName(), dto.getEmail());
        UserProfile created = userProfileService.createProfile(profile);
        return ResponseEntity
                .created(URI.create("/api/users/" + created.getUsername()))
                .body(new UserProfileDto(created));
    }

    @GetMapping("/me")
    @Operation(summary = "Get the current user's profile", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<UserProfileDto> getCurrentUser(@AuthenticationPrincipal JwtAuthenticationToken principal) {
        String username = principal.getName();
        Optional<UserProfile> profile = userProfileService.getProfile(username);
        return profile.map(p -> ResponseEntity.ok(new UserProfileDto(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{username}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Get a profile by username", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<UserProfileDto> getByUsername(@PathVariable String username) {
        return userProfileService.getProfile(username)
                .map(p -> ResponseEntity.ok(new UserProfileDto(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
