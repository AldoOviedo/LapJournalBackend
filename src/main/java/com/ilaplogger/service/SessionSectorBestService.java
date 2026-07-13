package com.ilaplogger.service;

import com.ilaplogger.dto.CreateSectorSessionBestDTO;
import com.ilaplogger.dto.SessionSectorBestDTO;
import com.ilaplogger.exception.BadRequestException;
import com.ilaplogger.exception.ResourceNotFoundException;
import com.ilaplogger.exception.UnauthorizedException;
import com.ilaplogger.model.Session;
import com.ilaplogger.model.SessionSectorBest;
import com.ilaplogger.model.TrackSector;
import com.ilaplogger.model.User;
import com.ilaplogger.repo.SessionRepository;
import com.ilaplogger.repo.SessionSectorBestRepository;
import com.ilaplogger.repo.TrackSectorRepository;
import com.ilaplogger.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class SessionSectorBestService {



    private final SessionSectorBestRepository sessionSectorBestRepository;
    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;
    private final TrackSectorRepository trackSectorRepository;


    public SessionSectorBestService(SessionSectorBestRepository sessionSectorBestRepository, UserRepository userRepository, SessionRepository sessionRepository, TrackSectorRepository trackSectorRepository) {
        this.sessionSectorBestRepository = sessionSectorBestRepository;
        this.userRepository = userRepository;
        this.sessionRepository = sessionRepository;
        this.trackSectorRepository = trackSectorRepository;
    }

    public List<SessionSectorBestDTO> getSectorBestsBySession(Long sessionId, String email) {
        getOwnedSession(sessionId, email);
        return sessionSectorBestRepository.findBySessionId(sessionId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public SessionSectorBestDTO addSectorBest(Long sessionId, CreateSectorSessionBestDTO request, String email) {
        Session session = getOwnedSession(sessionId, email);   // checks ownership AND gives you the session

        TrackSector sector = trackSectorRepository.findById(request.getTrackSectorId())
                .orElseThrow(() -> new ResourceNotFoundException("Track sector not found"));

        SessionSectorBest best = new SessionSectorBest();
        best.setBestTimeMs(request.getBestTimeMs());
        best.setSession(session);        // ← uses the returned session
        best.setTrackSector(sector);     // ← the extra resolve step

        SessionSectorBest saved = sessionSectorBestRepository.save(best);
        return mapToDTO(saved);
    }

    public void deleteSectorBest(Long sessionId, Long sectorBestId, String email) {
        getOwnedSession(sessionId, email);

        SessionSectorBest best = sessionSectorBestRepository.findById(sectorBestId)
                .orElseThrow(() -> new ResourceNotFoundException("Sector best not found"));

        if (!best.getSession().getId().equals(sessionId)) {
            throw new BadRequestException("Sector best does not belong to this session");
        }

        sessionSectorBestRepository.deleteById(sectorBestId);
    }


    private Session getOwnedSession(Long sessionId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Session session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found"));

        if (!session.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("Not authorized to access this session");
        }

        return session;
    }

    public SessionSectorBestDTO mapToDTO(SessionSectorBest sessionSectorBest){
        SessionSectorBestDTO dto = new SessionSectorBestDTO();
        dto.setId(sessionSectorBest.getId());
        dto.setBestTimeMs(sessionSectorBest.getBestTimeMs());
        dto.setSectorId(sessionSectorBest.getTrackSector().getId());
        dto.setSectorName(sessionSectorBest.getTrackSector().getName());
        return dto;
    }
}
