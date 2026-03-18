package com.dispatchsystem.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.dispatchsystem.models.FireStation;
import com.dispatchsystem.models.Incident;
import com.dispatchsystem.models.Truck;

class DispatchCenterTest {

    private DispatchCenter dispatchCenter;
    private FireStation stationA;
    private FireStation stationB;

    @BeforeEach
    void setUp() {

        dispatchCenter = new DispatchCenter();

        stationA = new FireStation("North Station", 10.0, 10.0);
        stationB = new FireStation("South Station", 0.0, 0.0);
    
        stationA.addTruck(new Truck(stationA));
        stationA.addTruck(new Truck(stationA));

        stationB.addTruck(new Truck(stationB));
        stationB.addTruck(new Truck(stationB));
    }

    @Test
    void shouldDispatchExactlyThreeTrucksForSingleFireIncident() {
        List<FireStation> stations = Arrays.asList(stationA, stationB);
        dispatchCenter.setFireStations(stations);
        Incident fireIncident = new Incident(Incident.IncidentType.FIRE, 5.0, 5.0);

        dispatchCenter.handleIncident(fireIncident);

        long idleTrucks = stations.stream()
                .flatMap(station -> station.getAllTrucks().stream())
                .filter(truck -> truck.getTruckState().isAvailable())
                .count();
        
        assertEquals(1, idleTrucks, "Should be exactly 1 available truck left after dispatching 3.");
    }

    @Test
    void shouldHandleNotEnoughAvailableTrucksForMultipleIncidents() {
        List<FireStation> stations = Arrays.asList(stationA, stationB);
        Incident fireIncident = new Incident(Incident.IncidentType.FIRE, 5.0, 5.0);
        Incident secondIncident = new Incident(Incident.IncidentType.FIRE, 6.0, 6.0);

        dispatchCenter.setFireStations(stations);
        dispatchCenter.handleIncident(fireIncident);
        dispatchCenter.handleIncident(secondIncident);

        long idleTrucks = stations.stream()
                .flatMap(station -> station.getAllTrucks().stream())
                .filter(truck -> truck.getTruckState().isAvailable())
                .count();
        
        assertEquals(0, idleTrucks, "Should be no available truck left after dispatching all 4.");
    }

    @Test
    void shouldNotThrowExceptionWhenIncidentOrStationsAreNull() {
        assertDoesNotThrow(() -> dispatchCenter.handleIncident(null),
                "Application should handle null with no NullPointerException.");
    }

    @Test
    void shouldNotThrowWhenStationsNotSet() {
        Incident incident = new Incident(Incident.IncidentType.FIRE, 5.0, 5.0);
        assertDoesNotThrow(() -> dispatchCenter.handleIncident(incident));
    }
}
