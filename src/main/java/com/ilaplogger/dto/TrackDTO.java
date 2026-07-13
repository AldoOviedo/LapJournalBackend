package com.ilaplogger.dto;

import lombok.Data;

import java.util.List;

@Data
public class TrackDTO {

    private Long id;

    private Integer iRacingTrackId;

    private String name;

    private String config;

    private String trackMapUrl;

    private List<TrackSectorDTO> sectors;

}
