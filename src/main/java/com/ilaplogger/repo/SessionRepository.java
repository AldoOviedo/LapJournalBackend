package com.ilaplogger.repo;

import com.ilaplogger.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByUserId(Long userId);
    List<Session> findByUserIdAndTrackId(Long userId, Long trackId);

    @Query("SELECT DISTINCT s FROM Session s " +
            "LEFT JOIN FETCH s.laps " +
            "LEFT JOIN FETCH s.sessionSectorBests " +
            "WHERE s.user.id = :userId")
    List<Session> findByUserIdWithDetails(@Param("userId") Long userId);

    @Query("SELECT DISTINCT s FROM Session s " +
            "LEFT JOIN FETCH s.laps " +
            "LEFT JOIN FETCH s.sessionSectorBests " +
            "WHERE s.user.id = :userId AND s.track.id = :trackId")
    List<Session> findByUserIdAndTrackIdWithDetails(@Param("userId") Long userId, @Param("trackId") Long trackId);

    @Query("SELECT DISTINCT s FROM Session s " +
            "LEFT JOIN FETCH s.laps " +
            "LEFT JOIN FETCH s.sessionSectorBests " +
            "WHERE s.id = :id")
    Optional<Session> findByIdWithDetails(@Param("id") Long id);


}
