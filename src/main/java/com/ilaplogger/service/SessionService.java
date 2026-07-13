package com.ilaplogger.service;

import com.ilaplogger.dto.CreateSessionDTO;
import com.ilaplogger.dto.LapDTO;
import com.ilaplogger.dto.SessionDTO;
import com.ilaplogger.dto.SessionSectorBestDTO;
import com.ilaplogger.exception.ResourceNotFoundException;
import com.ilaplogger.exception.UnauthorizedException;
import com.ilaplogger.model.Session;
import com.ilaplogger.model.Track;
import com.ilaplogger.model.User;
import com.ilaplogger.repo.SessionRepository;
import com.ilaplogger.repo.TrackRepository;
import com.ilaplogger.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final TrackRepository trackRepository;

    public SessionService(SessionRepository sessionRepository, UserRepository userRepository, TrackRepository trackRepository) {
        this.sessionRepository = sessionRepository;
        this.userRepository = userRepository;
        this.trackRepository = trackRepository;
    }

    public List<SessionDTO> getSessionsByUserId(Long userId) {
        return sessionRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<SessionDTO> getMySessionsByTrack(String email, Long trackId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return sessionRepository.findByUserIdAndTrackIdWithDetails(user.getId(), trackId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    // SessionService.getSessionById — add @Transactional so sessionSectorBests lazy-loads during mapping
    @Transactional(readOnly = true)
    public Optional<SessionDTO> getSessionById(Long id, String email) {
        return sessionRepository.findByIdWithDetails(id)
                .filter(session -> session.getUser().getEmail().equals(email))
                .map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public List<SessionDTO> getMySessions(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return sessionRepository.findByUserIdWithDetails(user.getId())
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public SessionDTO createSession(CreateSessionDTO request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Track track = trackRepository.findById(request.getTrackId())
                .orElseThrow(() -> new ResourceNotFoundException("Track not found"));

        Session session = new Session();
        session.setSessionName(request.getSessionName());
        session.setType(request.getType());
        session.setTrack(track);
        session.setUser(user);
        session.setAddedOn(LocalDateTime.now());

        Session saved = sessionRepository.save(session);
        return mapToDTO(saved);
    }

    public void deleteSession(Long id, String email) {
        Session session = sessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found"));
        if (!session.getUser().getEmail().equals(email)) {
            throw new UnauthorizedException("Not authorized to delete this session");
        }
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
