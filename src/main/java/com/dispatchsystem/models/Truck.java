package com.dispatchsystem.models;

import java.util.concurrent.atomic.AtomicInteger;

import com.dispatchsystem.states.*;

public class Truck {

    private ITruckState currentTruckState;
    private int elapsedTime;
    private final FireStation truckFireStation;
    private final int truckId;
    private static final AtomicInteger idCounter = new AtomicInteger(0);
    private Incident targetIncident;

    public Truck(FireStation fireStation) {
        this.currentTruckState = new IdleState();
        this.elapsedTime = 0;
        this.truckFireStation = fireStation;
        this.truckId = idCounter.getAndIncrement();
    }

    public void incrementTime() {
        this.elapsedTime++;
    }
    
    public void updateTruckState() {
        currentTruckState.update(this);
    }
    
    public ITruckState getTruckState() {
        return this.currentTruckState;
    }
    public void setTruckState(ITruckState state) {
        this.currentTruckState = state;
        this.elapsedTime = 0;
    }

    public int getElapsedTime() {
        return this.elapsedTime;
    }

    public int getTruckId() {
        return this.truckId;
    }

    public FireStation getTruckFireStation() {
        return this.truckFireStation;
    }

    public Incident getTargetIncident() {
        return targetIncident;
    }

    public void setTargetIncident(Incident targetIncident) {
        this.targetIncident = targetIncident;
    }
}
