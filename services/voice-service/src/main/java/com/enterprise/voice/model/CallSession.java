package com.enterprise.voice.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Entity representing a voice/IVR call session.  Stores the caller's phone
 * number, the current status of the call and timestamps for auditing.
 */
@Entity
@Table(name = "call_sessions")
public class CallSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sessionId;

    @Column(nullable = false)
    private String callerNumber;

    @Enumerated(EnumType.STRING)
    private CallStatus status;

    private Instant createdAt;
    private Instant updatedAt;

    private String lastPrompt;

    public CallSession() {
    }

    public CallSession(String sessionId, String callerNumber) {
        this.sessionId = sessionId;
        this.callerNumber = callerNumber;
        this.status = CallStatus.INITIATED;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getCallerNumber() {
        return callerNumber;
    }

    public void setCallerNumber(String callerNumber) {
        this.callerNumber = callerNumber;
    }

    public CallStatus getStatus() {
        return status;
    }

    public void setStatus(CallStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLastPrompt() {
        return lastPrompt;
    }

    public void setLastPrompt(String lastPrompt) {
        this.lastPrompt = lastPrompt;
    }
}
