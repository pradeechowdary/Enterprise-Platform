package com.enterprise.telemetry.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Entity representing a telemetry event or metric.  Each event records a type
 * and a payload which may be JSON or a simple string depending on the use case.
 */
@Entity
@Table(name = "metric_events")
public class MetricEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false, length = 1024)
    private String payload;

    private Instant timestamp;

    public MetricEvent() {
    }

    public MetricEvent(String type, String payload) {
        this.type = type;
        this.payload = payload;
        this.timestamp = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
