package com.ilaplogger.service;

import com.ilaplogger.dto.SessionSectorBestDTO;
import com.ilaplogger.model.SessionSectorBest;
import com.ilaplogger.repo.SessionSectorBestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class SessionSectorBestService {



    private final SessionSectorBestRepository sessionSectorBestRepository;


    public SessionSectorBestService(SessionSectorBestRepository sessionSectorBestRepository) {
        this.sessionSectorBestRepository = sessionSectorBestRepository;
    }

    public List<SessionSectorBestDTO> getSectorBestsBySessionId(Long id){
       return sessionSectorBestRepository.findBySessionId(id)
               .stream()
               .map(this::mapToDTo)
        .collect(Collectors.toList());

    }

    public SessionSectorBestDTO addSectorBest(SessionSectorBest sessionSectorBest){
       SessionSectorBest saved = sessionSectorBestRepository.save(sessionSectorBest);
        return mapToDTo(saved);

    }

    public void deleteSectorBest(Long id){
        sessionSectorBestRepository.deleteById(id);
    }

        private SessionSectorBestDTO mapToDTo (SessionSectorBest sessionSectorBest) {
            SessionSectorBestDTO dto = new SessionSectorBestDTO();
            dto.setId(sessionSectorBest.getId());
            dto.setBestTimeMs(sessionSectorBest.getBestTimeMs());
            dto.setSectorName(sessionSectorBest.getTrackSector().getName());
            dto.setSectorId(sessionSectorBest.getTrackSector().getId());

            return dto;
        }
}
