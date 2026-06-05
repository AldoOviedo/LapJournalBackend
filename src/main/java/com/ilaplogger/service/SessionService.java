package com.ilaplogger.service;

import com.ilaplogger.dto.LapDTO;
import com.ilaplogger.dto.SessionDTO;
import com.ilaplogger.dto.SessionSectorBestDTO;
import com.ilaplogger.model.Session;
import com.ilaplogger.repo.SessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Service
public class SessionService {

    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public List<SessionDTO> getSessionsByUserId(Long userId) {
        return sessionRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<SessionDTO> getSessionsByUserIdAndTrackId(Long userId, Long trackId) {
        return sessionRepository.findByUserIdAndTrackId(userId, trackId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<SessionDTO> getSessionById(Long id) {
        return sessionRepository.findById(id)
                .map(this::mapToDTO);
    }

    public SessionDTO createSession(Session session) {
        Session saved = sessionRepository.save(session);
        return mapToDTO(saved);
    }

    public void deleteSession(Long id) {
        sessionRepository.deleteById(id);
    }

    private SessionDTO mapToDTO(Session session) {
        SessionDTO dto = new SessionDTO();
        dto.setId(session.getId());
        dto.setSessionName(session.getSessionName());
        dto.setType(session.getType());
        dto.setAddedOn(session.getAddedOn());
        dto.setTrackId(session.getTrack().getId());
        dto.setTrackName(session.getTrack().getName());
        dto.setUserId(session.getUser().getId());
        dto.setLaps(session.getLaps().stream()
                .map(lap -> {
                    LapDTO lapDTO = new LapDTO();
                    lapDTO.setId(lap.getId());
                    lapDTO.setLapCount(lap.getLapCount());
                    lapDTO.setLapTimeMs(lap.getLapTimeMs());
                    return lapDTO;
                })
                .collect(Collectors.toList()));
        dto.setSessionSectorBestList(session.getSessionSectorBests().stream()
                .map(best -> {
                    SessionSectorBestDTO bestDTO = new SessionSectorBestDTO();
                    bestDTO.setId(best.getId());
                    bestDTO.setBestTimeMs(best.getBestTimeMs());
                    bestDTO.setSectorId(best.getTrackSector().getId());
                    bestDTO.setSectorName(best.getTrackSector().getName());
                    return bestDTO;
                })
                .collect(Collectors.toList()));
        return dto;
    }


}
