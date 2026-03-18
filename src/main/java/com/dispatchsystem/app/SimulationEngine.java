package com.dispatchsystem.app;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dispatchsystem.models.*;
import com.dispatchsystem.repositories.StationRepository;

public class SimulationEngine {


    private static final Logger log = LoggerFactory.getLogger(SimulationEngine.class);

    private List<FireStation> fireStations = new ArrayList<>();
    private List<Incident> activeIncidents = new ArrayList<>();
    private int currentTimeStep = 0;
    
    private DispatchCenter dispatchCenter;
    private StationRepository repository;
    private Random random;

    public SimulationEngine(DispatchCenter dispatchCenter, StationRepository stationRepository, Random random) {
        this.dispatchCenter = dispatchCenter;
        this.repository = stationRepository;
        this.random = random;
    }

    public void setup() {

        this.fireStations = repository.loadStationsFromFile(SimulationConfig.getDATA());
        dispatchCenter.setFireStations(this.fireStations);

        for(FireStation fireStation : fireStations) {
            for(int i=0; i<SimulationConfig.getTrucksPerStation(); i++) {
                fireStation.addTruck(new Truck(fireStation));
            }
            log.info("[CONFIG] Added trucks to {}", fireStation.getName());

            dispatchCenter.addObserver(fireStation);
            log.info("[CONFIG] Station {} added to observer list.", fireStation.getName());
        }
    }

    public void tick() {

        currentTimeStep++;

        if(currentTimeStep % SimulationConfig.getIncidentSpawnInterval() == 0) {
            Incident newIncident = drawIncident();
            activeIncidents.add(newIncident);
            log.info("[SIMUL] New incident: " + newIncident.getType());
        }
        
        for(Incident incident : activeIncidents) {
            if(!isIncidentAssignedToAnyTruck(incident)) {
                dispatchCenter.handleIncident(incident);
            }
        }

        for(FireStation fireStation : fireStations) {
            for(Truck truck : fireStation.getAllTrucks()){
                truck.updateTruckState();
            }
        }
        cleanupIncident();
    }

    private void cleanupIncident() {
        activeIncidents.removeIf(Incident::isResolved);
    }

    private boolean isIncidentAssignedToAnyTruck(Incident incident) {
        for (FireStation fireStation : fireStations) {
            for (Truck truck : fireStation.getAllTrucks()) {
                if (truck.getTargetIncident() == incident) {
                    return true;
                }
            }
        }
        return false;
    }

    public Incident drawIncident() {

        Incident.IncidentType type;
        
        if(random.nextDouble() < SimulationConfig.getFireProbability()) {
            type = Incident.IncidentType.FIRE;
        }
        else {
            type = Incident.IncidentType.LOCAL_INCIDENT;
        }


        double randomLatitude = SimulationConfig.getMinLat() + (SimulationConfig.getMaxLat() - SimulationConfig.getMinLat()) * random.nextDouble();
        double randomLongitude = SimulationConfig.getMinLon() + (SimulationConfig.getMaxLon() - SimulationConfig.getMinLon()) * random.nextDouble();

        return new Incident(type, randomLatitude, randomLongitude);
    }

    public List<Truck> getAllTrucksFromStation(FireStation fireStation) {
        return fireStation.getAllTrucks();
    }

    public List<Truck> getAllTrucks() {
        List<Truck> allTrucks = new ArrayList<>();
        for(FireStation fireStation : this.fireStations) {
            allTrucks.addAll(fireStation.getAllTrucks());
        }
        return allTrucks;
    }

    public List<FireStation> getFireStations() {
        return this.fireStations;
    }

    public List<Incident> getActiveIncidents() {
        return this.activeIncidents;
    }
}
