package com.dispatchsystem.states;

import java.util.concurrent.ThreadLocalRandom;

import com.dispatchsystem.app.SimulationConfig;
import com.dispatchsystem.models.*;

public class ReturningState implements ITruckState {

    private final int travelTime;
    public ReturningState() {
        this.travelTime = ThreadLocalRandom.current().nextInt(Math.max(1, SimulationConfig.getMaxReturnTime())) + 1;
    }

    @Override
    public void update(Truck truck) {

        if(truck.getElapsedTime() >= travelTime) {
            truck.setTruckState(new IdleState());
        }
        else{
            truck.incrementTime();
        }
    }

    @Override
    public int getTimeRemaining(Truck truck) {
        return Math.max(0, travelTime - truck.getElapsedTime());
    }

    @Override
    public String toString() {
        return "RETURNING";
    }

    @Override
    public boolean isAvailable(){
        return false;
    }    
}