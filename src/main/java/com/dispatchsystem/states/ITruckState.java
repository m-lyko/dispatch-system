package com.dispatchsystem.states;

import com.dispatchsystem.models.Truck;

public interface ITruckState {
    void update(Truck truck);
    int getTimeRemaining(Truck truck);
    boolean isAvailable();
}

