package com.ilaplogger.config;

import com.ilaplogger.model.Track;
import com.ilaplogger.model.TrackSector;
import com.ilaplogger.repo.TrackRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final TrackRepository trackRepository;

    public DataSeeder(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    @Override
    public void run(String... args) {
        if (trackRepository.count() > 0) {
            return; // already seeded, don't duplicate
        }

        seedTrack(47, "Laguna Seca", "Grand Prix", "S1", "S2", "S3");
        seedTrack(18, "Watkins Glen", "Boot", "S1", "S2", "S3");
        seedTrack(166, "Road America", "Full", "S1", "S2", "S3");
    }

    private void seedTrack(Integer iRacingId, String name, String config, String... sectorNames) {
        Track track = new Track();
        track.setIRacingTrackId(iRacingId);
        track.setName(name);
        track.setConfig(config);

        for (String sectorName : sectorNames) {
            TrackSector sector = new TrackSector();
            sector.setName(sectorName);
            sector.setTrack(track);
            track.getSectors().add(sector);
        }

        trackRepository.save(track);
    }
}
