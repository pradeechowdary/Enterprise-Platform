package com.enterprise.telemetry.repository;

import com.enterprise.telemetry.model.MetricEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MetricEventRepository extends JpaRepository<MetricEvent, Long> {
}
