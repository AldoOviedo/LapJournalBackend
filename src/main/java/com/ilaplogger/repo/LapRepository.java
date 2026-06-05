package com.ilaplogger.repo;

import com.ilaplogger.model.Lap;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LapRepository extends JpaRepository<Lap,Long> {

    List<Lap> findBySessionId(Long sessionId);
}
