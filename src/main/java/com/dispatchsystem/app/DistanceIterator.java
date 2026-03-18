package com.dispatchsystem.app;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import com.dispatchsystem.models.FireStation;

public class DistanceIterator implements Iterator<FireStation> {

    private List<FireStation> sortedFireStations;
    private int position = 0;

    public DistanceIterator(List<FireStation> stations, double incidentLatitude, double incidentLongitude) {
        
        this.sortedFireStations = new ArrayList<>(stations);

        sortedFireStations.sort(Comparator.comparingDouble(fs->
            fs.calculateDistance(incidentLatitude, incidentLongitude)
        ));
    }

    @Override
    public boolean hasNext() {
        return position < sortedFireStations.size();
    }

    @Override
    public FireStation next() {
        return sortedFireStations.get(position++);
    }
}
