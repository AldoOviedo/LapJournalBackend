package com.ilaplogger.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Data
@Entity
@Table(name = "track")
public class Track {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Integer iRacingTrackId;

    private String name;

    private String config;

    private String trackMapUrl;

    @OneToMany(mappedBy = "track", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("track")
    private List<TrackSector> sectors = new ArrayList<>();

    @OneToMany(mappedBy = "track", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("track")
    private List<Session> sessions = new ArrayList<>();
}
