package com.ilaplogger.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Entity
@Data
@Table(name = "track_sector")
public class TrackSector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "track_id")
    private Track track;


    @OneToMany(mappedBy = "trackSector", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("trackSector")
    private List<SessionSectorBest> sessionSectorBest = new ArrayList<>();

}
