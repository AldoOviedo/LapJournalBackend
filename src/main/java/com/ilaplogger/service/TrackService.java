package com.ilaplogger.service;

import com.ilaplogger.dto.TrackDTO;
import com.ilaplogger.dto.TrackSectorDTO;
import com.ilaplogger.model.Track;
import com.ilaplogger.repo.TrackRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrackService {

    private final TrackRepository trackRepository;

    public TrackService(TrackRepository trackRepository) {

        this.trackRepository = trackRepository;
    }

    public List<TrackDTO> getAllTracks() {
        return trackRepository.findAllWithSectors()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<TrackDTO> getTrackById(Long id) {
        return trackRepository.findByIdWithSectors(id)
                .map(this::mapToDTO);
    }

    private TrackDTO mapToDTO(Track track) {
        TrackDTO dto = new TrackDTO();
        dto.setId(track.getId());
        dto.setName(track.getName());
        dto.setConfig(track.getConfig());
        dto.setIRacingTrackId(track.getIRacingTrackId());
        dto.setTrackMapUrl(track.getTrackMapUrl());
        dto.setSectors(track.getSectors().stream()
                .map(sector -> {
                    TrackSectorDTO sectorDTO = new TrackSectorDTO();
                    sectorDTO.setId(sector.getId());
                    sectorDTO.setName(sector.getName());
                    return sectorDTO;
                })
                .collect(Collectors.toList()));
        return dto;
    }

}
