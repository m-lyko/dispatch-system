package com.dispatchsystem.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

import com.dispatchsystem.models.FireStation;

class DistanceIteratorTest {

    @Test
    void testIteratorSortsByDistance() {
        
        FireStation far = new FireStation("Far", 10.0, 10.0);
        FireStation near = new FireStation("Near", 1.0, 1.0);
        FireStation medium = new FireStation("Medium", 5.0, 5.0);

        List<FireStation> stations = Arrays.asList(far, near, medium);

        DistanceIterator iterator = new DistanceIterator(stations, 0.0, 0.0);

        assertTrue(iterator.hasNext());
        assertEquals("Near", iterator.next().getName());
        assertEquals("Medium", iterator.next().getName());
        assertEquals("Far", iterator.next().getName());
        assertFalse(iterator.hasNext());
    }
}
