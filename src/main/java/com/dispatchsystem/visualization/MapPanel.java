package com.dispatchsystem.visualization;

import javax.swing.*;

import com.dispatchsystem.app.SimulationConfig;
import com.dispatchsystem.models.*;
import com.dispatchsystem.states.*;
import java.awt.*;
import java.util.List;


public class MapPanel extends JPanel {

    private List<FireStation> stations;
    private List<Incident> incidents;

    public MapPanel(List<FireStation> stations, List<Incident> incidents) {
        this.stations = stations;
        this.incidents = incidents;
        this.setBackground(new Color(30, 30, 30));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setFont(new Font("SansSerif", Font.BOLD, 11));

        int w = getWidth();
        int h = getHeight();

        for (int i = 0; i < stations.size(); i++) {
            FireStation fs = stations.get(i);
            int x = convertLonToX(fs.getLongitude(), w);
            int y = convertLatToY(fs.getLatitude(), h);

            g2.setColor(Color.CYAN);
            g2.fillRect(x - SimulationConfig.getStationSize()/2, y - SimulationConfig.getStationSize()/2, SimulationConfig.getStationSize(), SimulationConfig.getStationSize());
            
            long available = fs.getAvailableTrucks().size();
            long total = fs.getAllTrucks().size();
            String label = fs.getName() + " [" + available + "/" + total + "]";

            // Adjusting station labels to avoid overlap
            int yOffset = -10; 
            switch (i) {
                case 1: // JRG-2
                case 2: // JRG-3
                case 5: // JRG-6
                case 8: // JRG-ASPIRANCI
                    yOffset = 20; 
                    break;
                default:
                    yOffset = -10;
                    break;
            }

            int stringWidth = g2.getFontMetrics().stringWidth(label);
            g2.drawString(label, x - (stringWidth / 2), y + yOffset);
        }

        for (Incident inc : incidents) {
            int x = convertLonToX(inc.getLongitude(), w);
            int y = convertLatToY(inc.getLatitude(), h);

            g2.setColor(Color.RED);
            g2.fillOval(x - 6, y - 6, 12, 12);
            g2.setColor(new Color(255, 0, 0, 100));
            g2.fillOval(x - 12, y - 12, 24, 24);
            
            g2.setColor(Color.WHITE);
            g2.drawString(inc.getType().toString(), x + 10, y + 5);
        }

        for (FireStation fs : stations) {
            for (Truck truck : fs.getAllTrucks()) {
                drawTruck(g2, truck, fs, w, h);
            }
        }
    }

    // Visualization/MapPanel.java

    private void drawTruck(Graphics2D g2, Truck truck, FireStation station, int w, int h) {
        int stationX = convertLonToX(station.getLongitude(), w);
        int stationY = convertLatToY(station.getLatitude(), h);
        
        int currentX = stationX;
        int currentY = stationY;
        Color truckColor = Color.GREEN;

        Incident target = truck.getTargetIncident();
        
        // Calculating animation progress
        int timeRemaining = truck.getTruckState().getTimeRemaining(truck);
        int elapsedTime = truck.getElapsedTime();
        int totalDuration = elapsedTime + timeRemaining;

        double progress = (totalDuration == 0) ? 1.0 : (double) elapsedTime / totalDuration;
        
        if (progress > 1.0) progress = 1.0;

        if (target != null && truck.getTruckState() instanceof EnRouteState) {
            int targetX = convertLonToX(target.getLongitude(), w);
            int targetY = convertLatToY(target.getLatitude(), h);
            
            truckColor = Color.YELLOW;

            int lineX = stationX + (int)((targetX - stationX) * progress);
            int lineY = stationY + (int)((targetY - stationY) * progress);
            
            // Route visualization
            g2.setColor(new Color(255, 255, 0, 100));
            g2.drawLine(stationX, stationY, targetX, targetY);
            
            // Calculating offset to avoid trucks overlapping
            int offset = (truck.getTruckId() % 3) * 5; 
            
            currentX = lineX + offset;
            currentY = lineY + offset;

            g2.setColor(truckColor);
            g2.fillOval(currentX - 3, currentY - 3, 6, 6);
        } 
        else if (target != null && truck.getTruckState() instanceof ReturningState) {
            int targetX = convertLonToX(target.getLongitude(), w);
            int targetY = convertLatToY(target.getLatitude(), h);

            truckColor = Color.ORANGE;

            int lineX = targetX + (int)((stationX - targetX) * progress);
            int lineY = targetY + (int)((stationY - targetY) * progress);
            
            g2.setColor(new Color(255, 165, 0, 100));
            g2.drawLine(targetX, targetY, stationX, stationY);

            int offset = (truck.getTruckId() % 3) * 5;

            currentX = lineX + offset;
            currentY = lineY + offset;

            g2.setColor(truckColor);
            g2.fillOval(currentX - 3, currentY - 3, 6, 6);
        }
        else if (truck.getTruckState() instanceof ActionState && target != null) {
            int centerX = convertLonToX(target.getLongitude(), w);
            int centerY = convertLatToY(target.getLatitude(), h);
            
            g2.setColor(Color.RED);
            
            // Arranging trucks around the incident
            int angle = (truck.getTruckId() * 45); 
            int dist = SimulationConfig.getTruckActionRadius(); 
            int offsetX = (int)(Math.cos(Math.toRadians(angle)) * dist);
            int offsetY = (int)(Math.sin(Math.toRadians(angle)) * dist);
            
            currentX = centerX + offsetX;
            currentY = centerY + offsetY;
            
            g2.fillOval(currentX - 3, currentY - 3, 6, 6);
        }

        if (timeRemaining > 0) {
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 10)); 
            
            g2.drawString(String.valueOf(timeRemaining) + "s", currentX + 8, currentY - 5);
            
            g2.setFont(new Font("SansSerif", Font.BOLD, 11)); 
        }
    }

    private int convertLonToX(double lon, int width) {
        return (int) ((lon - SimulationConfig.getMinLon()) / (SimulationConfig.getMaxLon() - SimulationConfig.getMinLon()) * width);
    }

    private int convertLatToY(double lat, int height) {
        return (int) (height - ((lat - SimulationConfig.getMinLat()) / (SimulationConfig.getMaxLat() - SimulationConfig.getMinLat()) * height));
    }
}