package com.ilaplogger.controller;


import com.ilaplogger.dto.CreateSectorSessionBestDTO;
import com.ilaplogger.dto.SessionSectorBestDTO;
import com.ilaplogger.service.SessionSectorBestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions/{sessionId}/sector-bests")
public class SessionSectorBestController {

    private final SessionSectorBestService sessionSectorBestService;

    public SessionSectorBestController(SessionSectorBestService sessionSectorBestService) {
        this.sessionSectorBestService = sessionSectorBestService;
    }

    @PostMapping
    public SessionSectorBestDTO createSector(@PathVariable Long sessionId,
                                             @RequestBody CreateSectorSessionBestDTO request,
                                             @AuthenticationPrincipal UserDetails userDetails){
        return sessionSectorBestService.addSectorBest(sessionId, request, userDetails.getUsername());

    }

    @DeleteMapping("/{sectorBestId}")
    public ResponseEntity<Void> deleteSector(@PathVariable Long sessionId,
                                             @PathVariable Long sectorBestId,
                                             @AuthenticationPrincipal UserDetails userDetails) {
        sessionSectorBestService.deleteSectorBest(sessionId, sectorBestId, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<SessionSectorBestDTO> getSectors(@PathVariable Long sessionId,
                                                 @AuthenticationPrincipal UserDetails userDetails) {
        return sessionSectorBestService.getSectorBestsBySession(sessionId, userDetails.getUsername());
    }

}
