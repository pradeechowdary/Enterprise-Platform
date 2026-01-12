package com.enterprise.telemetry.controller;

import com.enterprise.telemetry.model.MetricEvent;
import com.enterprise.telemetry.service.TelemetryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST controller for ingesting and viewing telemetry events.  Event
 * ingestion is open to any authenticated client; listing events is
 * restricted to administrative roles.
 */
@RestController
@RequestMapping("/api/metrics")
@Tag(name = "Telemetry", description = "Endpoints for recording and retrieving telemetry events")
public class TelemetryController {
    private final TelemetryService telemetryService;

    public TelemetryController(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @PostMapping
    @Operation(summary = "Record a telemetry event", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<MetricEvent> record(@RequestParam String type, @RequestParam String payload) {
        MetricEvent event = telemetryService.recordEvent(type, payload);
        return ResponseEntity.created(URI.create("/api/metrics/" + event.getId())).body(event);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "List all telemetry events", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<List<MetricEvent>> list() {
        return ResponseEntity.ok(telemetryService.findAll());
    }
}
