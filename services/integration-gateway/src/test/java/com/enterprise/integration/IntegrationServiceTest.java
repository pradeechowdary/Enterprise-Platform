package com.enterprise.integration;

import com.enterprise.integration.service.IntegrationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Simple test verifying that the stubbed SOAP integration echoes the input.
 */
@SpringBootTest
class IntegrationServiceTest {
    @Autowired
    private IntegrationService integrationService;

    @Test
    void callSoapEcho_ShouldEcho() {
        String message = "hello";
        assertEquals("Echo: hello", integrationService.callSoapEcho(message));
    }
}
