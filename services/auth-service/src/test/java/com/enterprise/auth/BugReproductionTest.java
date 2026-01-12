package com.enterprise.auth;

import com.enterprise.auth.dto.RegisterRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Bug reproduction test for duplicate user registration.  Prior to the fix, the
 * service allowed multiple registrations with the same username.  This test
 * ensures that a second registration attempt results in a client error.
 */
@SpringBootTest
@AutoConfigureMockMvc
class BugReproductionTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private RegisterRequest request;

    @BeforeEach
    void init() {
        request = new RegisterRequest();
        request.setUsername("duplicateUser");
        request.setPassword("password");
        request.setRoles("ROLE_USER");
    }

    @Test
    void duplicateRegistration_ShouldReturnClientError() throws Exception {
        // First registration should succeed
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        // Second registration should fail (bad request)
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().is4xxClientError());
    }
}
