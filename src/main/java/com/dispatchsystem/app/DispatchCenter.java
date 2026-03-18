package com.dispatchsystem.app;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dispatchsystem.models.*;
import com.dispatchsystem.models.Incident.IncidentType;
import com.dispatchsystem.observers.*;
import com.dispatchsystem.states.*;
import com.dispatchsystem.strategies.*;

public class DispatchCenter {

    private static final Logger log = LoggerFactory.getLogger(DispatchCenter.class);
    private List<IObserver> observers = new ArrayList<>();
    private List<FireStation> fireStations;

    public void addObserver(IObserver observer){
        observers.add(observer);
    }

    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Incident incident) {
        for(IObserver observer : observers) {
            observer.update(incident);
        }
    }

    public void setFireStations(List<FireStation> stations) {
        this.fireStations = stations;
    }

    public void handleIncident(Incident incident) {
        
        if(incident == null || this.fireStations == null) {
            log.warn("[CENTER] Incident or fireStation list is null. Cannot handle incident.");
            return;
        }

        IIncidentStrategy strategy;
        IncidentType incidentType = incident.getType();
        switch(incidentType) {
                
            case FIRE -> strategy = new FireStrategy();
            case LOCAL_INCIDENT -> strategy = new EmergencyStrategy();
            default -> {
                log.error("[CENTER] Error: Unhandled event type!");
                return;
            }
        }

        this.notifyObservers(incident);
        this.dispatchTrucks(incident, this.fireStations, strategy);
    }

    public void dispatchTrucks(Incident incident, List<FireStation> allFireStations, IIncidentStrategy strategy) {

        int requiredTrucks = strategy.getRequiredTruckCount();
        int dispatchedTrucks = 0;

        DistanceIterator iterator = new DistanceIterator(allFireStations, incident.getLatitude(), incident.getLongitude());

        while(iterator.hasNext() && dispatchedTrucks < requiredTrucks) {
            FireStation currentFireStation = iterator.next();
            List<Truck> availableTrucks = currentFireStation.getAvailableTrucks();

            for(Truck truck : availableTrucks) {
                if(dispatchedTrucks == requiredTrucks) {
                    break;
                }
                truck.setTruckState(new EnRouteState());
                truck.setTargetIncident(incident);
                log.info("[CENTER] Dispatched TRUCK {} from STATION {}", truck.getTruckId(), currentFireStation.getName());
                dispatchedTrucks++;
            }
        }

        if(dispatchedTrucks < requiredTrucks) 
            log.warn("[CENTER] Warning: Not enough available trucks found! Dispatched: {}/{}", dispatchedTrucks, requiredTrucks);
        else {
            log.info("[CENTER] Success: Dispatched all {} trucks.", dispatchedTrucks);
        }
        incident.setDispatchedTrucksCount(dispatchedTrucks);
    }
}
