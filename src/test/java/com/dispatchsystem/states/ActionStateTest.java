package com.dispatchsystem.states;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import com.dispatchsystem.models.FireStation;
import com.dispatchsystem.models.Truck;

class ActionStateTest {

    @Test
    void testUpdateChangesStateWhenTimeIsUp() {
        
        Truck truck = new Truck(new FireStation("Station", 0.0, 0.0));
        ActionState actionState = new ActionState();
        truck.setTruckState(actionState);

        int timeNeeded = actionState.getTimeRemaining(truck);

        for(int i = 0; i < timeNeeded; i++) {
            truck.incrementTime();
        }

        actionState.update(truck);

        assertTrue(truck.getTruckState() instanceof ReturningState,
            "Truck state should change to ReturningState when action is completed.");
    }
    
}
