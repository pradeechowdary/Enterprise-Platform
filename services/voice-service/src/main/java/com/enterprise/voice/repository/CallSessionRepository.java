package com.enterprise.voice.repository;

import com.enterprise.voice.model.CallSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CallSessionRepository extends JpaRepository<CallSession, Long> {
    Optional<CallSession> findBySessionId(String sessionId);
}
