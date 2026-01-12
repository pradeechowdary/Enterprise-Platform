package com.enterprise.voice.controller;

import com.enterprise.voice.model.CallSession;
import com.enterprise.voice.service.VoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

/**
 * REST controller for voice/IVR flows.  Simulates a simple call centre
 * experience by returning prompts based on user input.
 */
@RestController
@RequestMapping("/api/voice")
@Tag(name = "Voice / IVR", description = "Endpoints for initiating and controlling voice flows")
public class VoiceController {
    private final VoiceService voiceService;

    public VoiceController(VoiceService voiceService) {
        this.voiceService = voiceService;
    }

    @PostMapping("/calls")
    @Operation(summary = "Start a new call", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<CallSession> startCall(@RequestParam String callerNumber) {
        CallSession session = voiceService.startCall(callerNumber);
        return ResponseEntity.created(URI.create("/api/voice/calls/" + session.getSessionId())).body(session);
    }

    @PostMapping("/calls/{sessionId}/input")
    @Operation(summary = "Handle user input during a call", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<String> handleInput(@PathVariable String sessionId, @RequestParam String input) {
        String prompt = voiceService.handleInput(sessionId, input);
        return ResponseEntity.ok(prompt);
    }

    @GetMapping("/calls/{sessionId}")
    @Operation(summary = "Get call session details", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<CallSession> getSession(@PathVariable String sessionId) {
        return voiceService.getSession(sessionId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
