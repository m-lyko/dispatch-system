package com.dispatchsystem.strategies;

public class FireStrategy implements IIncidentStrategy {

    @Override
    public int getRequiredTruckCount(){
        
        return 3;
    }
}