package com.ilaplogger.dto;

import com.ilaplogger.model.SessionType;
import lombok.Data;

@Data
public class CreateSessionDTO {
    private String sessionName;
    private Long trackId;
    private SessionType type;
}