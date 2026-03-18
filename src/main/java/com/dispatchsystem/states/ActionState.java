package com.dispatchsystem.states;

import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dispatchsystem.app.SimulationConfig;
import com.dispatchsystem.models.*;

public class ActionState implements ITruckState {

    private static final Logger log = LoggerFactory.getLogger(ActionState.class);

    private final int actionTime;

    public ActionState() {
        
        if(ThreadLocalRandom.current().nextDouble() < SimulationConfig.getFalseAlarmChance()) {
            this.actionTime = 0;
            log.info("[SIMUL] False alarm detected by incoming unit.");
        }
        else {
            int maxActionDiff = Math.max(1, SimulationConfig.getMaxActionTimeDiff());
            int minActionTime = Math.max(0, SimulationConfig.getMinActionTime());
            this.actionTime = ThreadLocalRandom.current().nextInt(maxActionDiff) + minActionTime;        
        }
    }

    @Override
    public void update(Truck truck) {

        if(truck.getElapsedTime() >= actionTime) {
            log.info("[SIMUL] Action completed: TRUCK {} from STATION {}", truck.getTruckId(), truck.getTruckFireStation().getName());
            
            if(truck.getTargetIncident() != null) {
                truck.getTargetIncident().reportTruckCompletion();
            }
            
            truck.setTruckState(new ReturningState());            
        }
        else {
            truck.incrementTime();
        }
    }

    @Override
    public int getTimeRemaining(Truck truck) {
        return Math.max(0, actionTime - truck.getElapsedTime());
    }

    @Override
    public String toString() {
        return "ACTIVE";
    }    

    @Override
    public boolean isAvailable(){
        return false;
    }    
    
}
