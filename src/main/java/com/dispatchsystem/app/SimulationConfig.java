package com.dispatchsystem.app;

import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimulationConfig {

    private static double MIN_LAT;
    private static double MAX_LAT;
    private static double MIN_LON;
    private static double MAX_LON;

    private static int TRUCKS_PER_STATION;
    private static int INCIDENT_SPAWN_INTERVAL;

    private static double FALSE_ALARM_CHANCE;
    private static int MIN_ACTION_TIME;
    private static int MAX_ACTION_TIME_DIFF;

    private static int STATION_SIZE;
    private static int TRUCK_ACTION_RADIUS;

    private static int MAX_TRAVEL_TIME;
    private static int MAX_RETURN_TIME;

    private static double FIRE_PROBABILITY;

    private static String DATA;

    private static final Logger log = LoggerFactory.getLogger(SimulationConfig.class);

    static {
        Properties properties = new Properties();

        try (InputStream input = SimulationConfig.class.getResourceAsStream("/application.properties")) {

            if (input != null) {
                properties.load(input);
            } 
            else {
                log.warn("[CONFIG] Warning: File application.properties not found.");
            }

            MIN_LAT = Double.parseDouble(properties.getProperty("map.min.lat", "49.94"));
            MAX_LAT = Double.parseDouble(properties.getProperty("map.max.lat", "50.16"));
            MIN_LON = Double.parseDouble(properties.getProperty("map.min.lon", "19.67"));
            MAX_LON = Double.parseDouble(properties.getProperty("map.max.lon", "20.15"));

            TRUCKS_PER_STATION = Integer.parseInt(properties.getProperty("station.trucks_per_station", "5"));
            INCIDENT_SPAWN_INTERVAL = Integer.parseInt(properties.getProperty("incident.spawn_interval", "10"));

            FALSE_ALARM_CHANCE = Double.parseDouble(properties.getProperty("incident.false_alarm_chance", "0.05"));
            FIRE_PROBABILITY = Double.parseDouble(properties.getProperty("incident.fire_probability", "0.3"));

            MIN_ACTION_TIME = Integer.parseInt(properties.getProperty("truck.action_time.min", "5"));
            MAX_ACTION_TIME_DIFF = Integer.parseInt(properties.getProperty("truck.action_time.max_diff", "21"));
            STATION_SIZE = Integer.parseInt(properties.getProperty("station.size", "10"));
            TRUCK_ACTION_RADIUS = Integer.parseInt(properties.getProperty("truck.action_radius", "20"));

            MAX_TRAVEL_TIME = Integer.parseInt(properties.getProperty("truck.travel_time.max", "4"));
            MAX_RETURN_TIME = Integer.parseInt(properties.getProperty("truck.return_time.max", "4"));

            DATA = properties.getProperty("station.data_file", "/stations.csv");

        } catch (Exception e) {
            log.error("[CONFIG] Critical error loading application " + e.getMessage());
            throw new RuntimeException("Failed to load application.properties", e);
        }
    }

    public static double getMinLat() {
        return MIN_LAT;
    }

    public static double getMaxLat() {
        return MAX_LAT;
    }

    public static double getMinLon() {
        return MIN_LON;
    }

    public static double getMaxLon() {
        return MAX_LON;
    }

    public static int getTrucksPerStation() {
        return TRUCKS_PER_STATION;
    }

    public static int getIncidentSpawnInterval() {
        return INCIDENT_SPAWN_INTERVAL;
    }

    public static double getFalseAlarmChance() {
        return FALSE_ALARM_CHANCE;
    }

    public static int getMinActionTime() {
        return MIN_ACTION_TIME;
    }

    public static int getMaxActionTimeDiff() {
        return MAX_ACTION_TIME_DIFF;
    }

    public static int getStationSize() {
        return STATION_SIZE;
    }

    public static int getTruckActionRadius() {
        return TRUCK_ACTION_RADIUS;
    }

    public static int getMaxTravelTime() {
        return MAX_TRAVEL_TIME;
    }

    public static int getMaxReturnTime() {
        return MAX_RETURN_TIME;
    }

    public static double getFireProbability() {
        return FIRE_PROBABILITY;
    }

    public static String getDATA() {
        return DATA;
    }
}
