package com.ilaplogger.repo;

import com.ilaplogger.model.SessionSectorBest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionSectorBestRepository extends JpaRepository<SessionSectorBest, Long> {
    List<SessionSectorBest> getSessionSectorBestsById(Long id);

    List<SessionSectorBest> findBySessionId(Long id);
}
