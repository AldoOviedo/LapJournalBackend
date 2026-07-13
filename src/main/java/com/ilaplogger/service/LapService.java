package com.ilaplogger.service;

import com.ilaplogger.dto.CreateLapDTO;
import com.ilaplogger.dto.LapDTO;
import com.ilaplogger.exception.BadRequestException;
import com.ilaplogger.exception.ResourceNotFoundException;
import com.ilaplogger.exception.UnauthorizedException;
import com.ilaplogger.model.Lap;
import com.ilaplogger.model.Session;
import com.ilaplogger.model.User;
import com.ilaplogger.repo.LapRepository;
import com.ilaplogger.repo.SessionRepository;
import com.ilaplogger.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LapService {

    private final LapRepository lapRepository;
    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;


    public LapService(LapRepository lapRepository, UserRepository userRepository, SessionRepository sessionRepository) {
        this.lapRepository = lapRepository;
        this.userRepository = userRepository;
        this.sessionRepository = sessionRepository;
    }

    public List<LapDTO> getLapsBySession(Long sessionId, String email) {
        getOwnedSession(sessionId, email);  // still does the ownership check, throws if not allowed
        return lapRepository.findBySessionId(sessionId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    public LapDTO addLap(Long sessionId, CreateLapDTO request, String email) {
        Session session = getOwnedSession(sessionId, email);

        Lap lap = new Lap();
        lap.setLapCount(request.getLapCount());
        lap.setLapTimeMs(request.getLapTimeMs());
        lap.setSession(session);

        Lap saved = lapRepository.save(lap);
        return mapToDTO(saved);
    }

    public void deleteLap(Long sessionId, Long lapId, String email) {
        Session session = getOwnedSession(sessionId, email);

        Lap lap = lapRepository.findById(lapId)
                .orElseThrow(() -> new ResourceNotFoundException("Lap not found"));

        if (!lap.getSession().getId().equals(session.getId())) {
            throw new BadRequestException("Lap does not belong to this session");
        }

        lapRepository.deleteById(lapId);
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

    public LapDTO mapToDTO(Lap lap) {
        LapDTO dto = new LapDTO();
        dto.setId(lap.getId());
        dto.setLapCount(lap.getLapCount());
        dto.setLapTimeMs(lap.getLapTimeMs());
        return dto;
    }



}
