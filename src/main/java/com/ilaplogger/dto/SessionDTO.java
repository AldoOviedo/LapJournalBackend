package com.ilaplogger.dto;

import com.ilaplogger.model.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SessionDTO {

    private Long id;

    private LocalDateTime addedOn;

    private String sessionName;

    private SessionType type;

    private Long trackId;

    private String trackName;

    private Long userId;

    private List<LapDTO> laps;

    private List<SessionSectorBestDTO> sessionSectorBestList;

}
