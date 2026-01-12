package com.enterprise.voice.model;

/**
 * Status of a call session.  Sessions transition through the IVR flow based
 * on user input and system prompts.
 */
public enum CallStatus {
    INITIATED,
    IN_PROGRESS,
    COMPLETED,
    FAILED
}