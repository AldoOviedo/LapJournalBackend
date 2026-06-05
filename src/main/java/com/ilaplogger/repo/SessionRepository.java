package com.ilaplogger.repo;

import com.ilaplogger.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByUserId(Long userId);
    List<Session> findByUserIdAndTrackId(Long userId, Long trackId);
}
