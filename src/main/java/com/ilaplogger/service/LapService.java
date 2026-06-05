package com.ilaplogger.service;

import com.ilaplogger.dto.LapDTO;
import com.ilaplogger.model.Lap;
import com.ilaplogger.repo.LapRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LapService {

    private final LapRepository lapRepository;


    public LapService(LapRepository lapRepository) {
        this.lapRepository = lapRepository;
    }

    public List<LapDTO> getLapsBySessionId(Long id){
        return lapRepository.findBySessionId(id)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public LapDTO addLap(Lap lap) {
         Lap savedLap = lapRepository.save(lap);
        return mapToDTO(savedLap);
    }

    private void deleteLap(Long id){
        lapRepository.deleteById(id);
    }

    public LapDTO mapToDTO(Lap lap) {
        LapDTO dto = new LapDTO();
        dto.setId(lap.getId());
        dto.setLapCount(lap.getLapCount());
        dto.setLapTimeMs(lap.getLapTimeMs());
        return dto;
    }

}
