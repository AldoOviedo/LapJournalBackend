package com.ilaplogger.dto;


import lombok.Data;

@Data
public class SessionSectorBestDTO {

    private Long id;

    private int bestTimeMs;

    private Long sectorId;

    private String sectorName;
}
