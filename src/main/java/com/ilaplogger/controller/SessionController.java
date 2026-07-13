package com.ilaplogger.controller;


import com.ilaplogger.dto.CreateSessionDTO;
import com.ilaplogger.dto.SessionDTO;
import com.ilaplogger.model.Session;
import com.ilaplogger.model.User;
import com.ilaplogger.repo.SessionRepository;
import com.ilaplogger.repo.UserRepository;
import com.ilaplogger.service.SessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;
    private final SessionService sessionService;

    public SessionController(UserRepository userRepository, SessionRepository sessionRepository, SessionService sessionService) {
        this.userRepository = userRepository;
        this.sessionRepository = sessionRepository;
        this.sessionService = sessionService;
    }

    @PostMapping
    public SessionDTO createSession(@RequestBody CreateSessionDTO request,
                                    @AuthenticationPrincipal UserDetails userDetails) {
        return sessionService.createSession(request, userDetails.getUsername());
    }

    @GetMapping
    public List<SessionDTO> getMySessions(@AuthenticationPrincipal UserDetails userDetails) {
        return sessionService.getMySessions(userDetails.getUsername());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SessionDTO> getSessionById(@PathVariable Long id,
                                                     @AuthenticationPrincipal UserDetails userDetails) {
        return sessionService.getSessionById(id, userDetails.getUsername())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("/track/{trackId}")
    public List<SessionDTO> getMySessionsByTrack(@PathVariable Long trackId,
                                                 @AuthenticationPrincipal UserDetails userDetails) {
        return sessionService.getMySessionsByTrack(userDetails.getUsername(), trackId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id,
                                              @AuthenticationPrincipal UserDetails userDetails) {
        sessionService.deleteSession(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }






}
