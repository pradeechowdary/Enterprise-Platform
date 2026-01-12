package com.enterprise.integration.controller;

import com.enterprise.integration.service.IntegrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller exposing integration endpoints.  Calls are delegated to the
 * underlying {@link IntegrationService} which manages protocol translation.
 */
@RestController
@RequestMapping("/api/integration")
@Tag(name = "Integration Gateway", description = "Endpoints for SOAP and external REST integrations")
public class IntegrationController {
    private final IntegrationService integrationService;

    public IntegrationController(IntegrationService integrationService) {
        this.integrationService = integrationService;
    }

    @GetMapping("/soap/echo/{message}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Call a legacy SOAP service", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<String> callSoap(@PathVariable String message) {
        return ResponseEntity.ok(integrationService.callSoapEcho(message));
    }

    @GetMapping("/rest/users")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Call an external REST API", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<String> callRest() {
        return ResponseEntity.ok(integrationService.callExternalUsersApi());
    }
}
