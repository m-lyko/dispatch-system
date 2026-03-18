package com.dispatchsystem.models;
public class Incident {
    

    public enum IncidentType {
        FIRE,
        LOCAL_INCIDENT,
    };

    private final IncidentType type;
    private final double latitude;
    private final double longitude;
    private boolean isResolved = false;
    private int dispatchedTrucksCount = 0;
    private int completedTrucksCount = 0;

    public Incident(IncidentType type, double latitude, double longitude) {
        this.type = type;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void reportTruckCompletion() {
        this.completedTrucksCount++;
        if(this.dispatchedTrucksCount > 0 && this.completedTrucksCount >= this.dispatchedTrucksCount){
            this.isResolved = true;
        }
    }

    public void setDispatchedTrucksCount(int count) {
        this.dispatchedTrucksCount = count;
    }

    public void setResolved(boolean status) {
        isResolved = status;
    }

    public IncidentType getType() { return type; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isResolved() { return isResolved; }

}
 