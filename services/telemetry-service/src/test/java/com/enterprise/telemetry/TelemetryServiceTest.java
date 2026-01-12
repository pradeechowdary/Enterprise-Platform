package com.enterprise.telemetry;

import com.enterprise.telemetry.model.MetricEvent;
import com.enterprise.telemetry.service.TelemetryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Simple test verifying that telemetry events can be persisted.
 */
@DataJpaTest
@Import(TelemetryService.class)
class TelemetryServiceTest {
    @Autowired
    private TelemetryService telemetryService;

    @Test
    void recordEvent_ShouldPersist() {
        MetricEvent event = telemetryService.recordEvent("test", "payload");
        assertNotNull(event.getId());
    }
}
