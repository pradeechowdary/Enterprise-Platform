package com.enterprise.telemetry.service;

import com.enterprise.telemetry.model.MetricEvent;
import com.enterprise.telemetry.repository.MetricEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TelemetryService {
    private final MetricEventRepository repository;

    public TelemetryService(MetricEventRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MetricEvent recordEvent(String type, String payload) {
        MetricEvent event = new MetricEvent(type, payload);
        return repository.save(event);
    }

    public List<MetricEvent> findAll() {
        return repository.findAll();
    }
}
