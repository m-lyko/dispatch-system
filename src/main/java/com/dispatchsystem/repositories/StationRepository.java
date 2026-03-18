package com.dispatchsystem.repositories;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import com.dispatchsystem.models.FireStation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StationRepository {

    private static final Logger log = LoggerFactory.getLogger(StationRepository.class);

    /**
     * Loads a list of fire stations from a file located in the 'resources'.
     * @param filePath Path to the file (e.g. "/stations.csv")
     * @return List of loaded stations (may be empty in case of error)
     */
    public List<FireStation> loadStationsFromFile(String filePath) {

        List<FireStation> loadedStations = new ArrayList<>();

        try (InputStream is = getClass().getResourceAsStream(filePath)) {

            if(is == null) {
                log.error("[CONFIG] Error: File not found {}", filePath);
                return loadedStations;
            }
            
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    
                    if (parts.length == 3) {
                        try {
                            String name = parts[0];
                            double lat = Double.parseDouble(parts[1]);
                            double lon = Double.parseDouble(parts[2]);
                            
                            loadedStations.add(new FireStation(name, lat, lon));
                        } catch (NumberFormatException e) {
                            log.error("[CONFIG] Error parsing coordinates for station: {}", parts[0]);
                        }
                    }
                }
                log.info("[CONFIG] Successfully loaded {} stations from the file.", loadedStations.size());
            }
        
        } catch (IOException e) {
            log.error("[CONFIG] Error loading stations: {}", e.getMessage(), e);
        }
            
        return loadedStations;
        
    } 
}
    