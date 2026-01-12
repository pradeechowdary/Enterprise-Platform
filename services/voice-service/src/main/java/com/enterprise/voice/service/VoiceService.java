package com.enterprise.voice.service;

import com.enterprise.voice.model.CallSession;
import com.enterprise.voice.model.CallStatus;
import com.enterprise.voice.repository.CallSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

/**
 * Service encapsulating basic IVR call flows.  In a real system this
 * component would interact with a telephony provider such as Twilio.
 */
@Service
public class VoiceService {
    private final CallSessionRepository repository;

    public VoiceService(CallSessionRepository repository) {
        this.repository = repository;
    }

    /**
     * Start a new call session for the given caller.  Generates a unique
     * session identifier and persists the session.
     */
    @Transactional
    public CallSession startCall(String callerNumber) {
        String sessionId = UUID.randomUUID().toString();
        CallSession session = new CallSession(sessionId, callerNumber);
        session.setLastPrompt("Welcome to the IVR. Press 1 for account balance, 2 to speak to an agent.");
        return repository.save(session);
    }

    /**
     * Handle input for an existing call session.  Updates the call state and
     * returns the next prompt to be played to the caller.
     */
    @Transactional
    public String handleInput(String sessionId, String input) {
        CallSession session = repository.findBySessionId(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid session"));
        String prompt;
        switch (input) {
            case "1" -> {
                prompt = "Your account balance is $100. Press 9 to end call.";
                session.setStatus(CallStatus.IN_PROGRESS);
            }
            case "2" -> {
                prompt = "Please hold while we transfer you to an agent.";
                session.setStatus(CallStatus.COMPLETED);
            }
            case "9" -> {
                prompt = "Thank you for calling. Goodbye.";
                session.setStatus(CallStatus.COMPLETED);
            }
            default -> {
                prompt = "Invalid selection. Please try again.";
            }
        }
        session.setLastPrompt(prompt);
        session.setUpdatedAt(java.time.Instant.now());
        repository.save(session);
        return prompt;
    }

    public Optional<CallSession> getSession(String sessionId) {
        return repository.findBySessionId(sessionId);
    }
}
