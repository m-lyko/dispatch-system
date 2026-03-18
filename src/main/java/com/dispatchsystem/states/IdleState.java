package com.dispatchsystem.states;

import com.dispatchsystem.models.*;

public class IdleState implements ITruckState {

    @Override
    public void update(Truck truck) {
        truck.setTargetIncident(null);
    }

    @Override
    public String toString() {
        return "IDLE";
    }

    @Override
    public int getTimeRemaining(Truck truck) {
        return 0;
    }

    @Override
    public boolean isAvailable(){
        return true;
    }
}