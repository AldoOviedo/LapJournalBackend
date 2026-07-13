package com.ilaplogger.controller;


import com.ilaplogger.dto.CreateLapDTO;
import com.ilaplogger.dto.LapDTO;
import com.ilaplogger.service.LapService;
import com.ilaplogger.service.SessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions/{sessionId}/laps")
public class LapController {

    private final SessionService sessionService;
    private final LapService lapService;

    public LapController(SessionService sessionService, LapService lapService) {
        this.sessionService = sessionService;
        this.lapService = lapService;
    }

    @PostMapping
    public LapDTO addLap(@PathVariable Long sessionId, @RequestBody CreateLapDTO request, @AuthenticationPrincipal UserDetails userDetails){
        return lapService.addLap(sessionId, request, userDetails.getUsername());
    }

    @DeleteMapping("/{lapId}")
    public ResponseEntity<Void> deleteLap(@PathVariable Long sessionId,
                                          @PathVariable Long lapId,
                                          @AuthenticationPrincipal UserDetails userDetails) {
        lapService.deleteLap(sessionId, lapId, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<LapDTO> getLaps(@PathVariable Long sessionId, @AuthenticationPrincipal
                                UserDetails userDetails){
        return lapService.getLapsBySession(sessionId, userDetails.getUsername());
    }




}
