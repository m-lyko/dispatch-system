package com.dispatchsystem.models;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dispatchsystem.observers.*;

public class FireStation implements IObserver {
    
    private static final Logger log = LoggerFactory.getLogger(FireStation.class);

    private final List<Truck> trucks = new ArrayList<>();
    private final double latitude;
    private final double longitude;
    private final String name;

    private final double EARTH_RADIUS = 6371.0;

    public FireStation(String name, double latitude, double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void addTruck(Truck truck) {
        this.trucks.add(truck);
    }

    public double calculateDistance(double incidentLatitude, double incidentLongitude) {
        double lat1Rad = Math.toRadians(this.latitude);
        double lat2Rad = Math.toRadians(incidentLatitude);
        double deltaLat = Math.toRadians(incidentLatitude - this.latitude);
        double deltaLon = Math.toRadians(incidentLongitude - this.longitude);

        double a = Math.pow(Math.sin(deltaLat / 2), 2) 
                 + Math.cos(lat1Rad) * Math.cos(lat2Rad) 
                 * Math.pow(Math.sin(deltaLon / 2), 2);
                 
        double c = 2 * Math.asin(Math.sqrt(a));

        return EARTH_RADIUS * c;
    }
    
    @Override
    public void update(Incident incident) {
        log.info("[STATION] {}: Received report of {} at position ({}, {})", 
        this.name,
        incident.getType(),
        incident.getLatitude(), 
        incident.getLongitude());        
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    
    public List<Truck> getAvailableTrucks() {
        List<Truck> availableTrucks = new ArrayList<>();
        for(Truck truck : trucks) {
            if(truck.getTruckState().isAvailable()) {
                availableTrucks.add(truck);
            }
        }
        return availableTrucks;
    }
    
    public List<Truck> getAllTrucks() {
        return java.util.Collections.unmodifiableList(this.trucks);
    }
    
    public String getName() { return this.name; }

}
