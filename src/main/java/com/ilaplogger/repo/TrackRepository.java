package com.ilaplogger.repo;

import com.ilaplogger.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TrackRepository extends JpaRepository<Track, Long> {

    @Query("SELECT DISTINCT t FROM Track t LEFT JOIN FETCH t.sectors")
    List<Track> findAllWithSectors();

    @Query("SELECT t FROM Track t LEFT JOIN FETCH t.sectors WHERE t.id = :id")
    Optional<Track> findByIdWithSectors(@Param("id") Long id);
}
