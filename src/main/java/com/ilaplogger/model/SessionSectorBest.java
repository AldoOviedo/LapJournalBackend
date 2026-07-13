package com.ilaplogger.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data
@Table(name = "session_sector_bests")
public class SessionSectorBest {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int bestTimeMs;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private Session session;

    @ManyToOne
    @JoinColumn(name = "track_sector_id")
    @EqualsAndHashCode.Exclude   // ← exclude the back-reference
    @ToString.Exclude
    private TrackSector trackSector;


}
