package com.enterprise.user;

import com.enterprise.user.model.UserProfile;
import com.enterprise.user.service.UserProfileService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple test verifying that profiles can be created and retrieved through the
 * service layer.  Uses {@link DataJpaTest} to test against an in‑memory
 * database.
 */
@DataJpaTest
@Import(UserProfileService.class)
class UserProfileServiceTest {
    @Autowired
    private UserProfileService userProfileService;

    @Test
    void createAndRetrieveProfile() {
        UserProfile profile = new UserProfile("janedoe", "Jane", "Doe", "jane@example.com");
        userProfileService.createProfile(profile);
        assertTrue(userProfileService.getProfile("janedoe").isPresent());
    }
}
