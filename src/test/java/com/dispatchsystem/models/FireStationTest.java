package com.dispatchsystem.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FireStationTest {
    
    @Test
    void testCalculateDistance() {
        FireStation station = new FireStation("Testing station", 0.0, 0.0);

        double distance = station.calculateDistance(3.0, 4.0);
        
        assertEquals(555.81, distance, 0.05, "Geographical distance should be approximately 555.81 km");
    }
}