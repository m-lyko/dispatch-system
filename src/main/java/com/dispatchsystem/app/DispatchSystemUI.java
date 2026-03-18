package com.dispatchsystem.app;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import com.dispatchsystem.models.Truck;
import com.dispatchsystem.visualization.MapPanel;

public class DispatchSystemUI {

    private SimulationEngine engine;
    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextArea logArea;
    private MapPanel mapPanel;

    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 700;
    private static final int SIMULATION_TICK_MS = 100;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                DispatchCenter center = new DispatchCenter();
                com.dispatchsystem.repositories.StationRepository repository = new com.dispatchsystem.repositories.StationRepository();
                java.util.Random random = new java.util.Random();

                SimulationEngine engine = new SimulationEngine(center, repository, random);

                DispatchSystemUI window = new DispatchSystemUI(engine);
                
                window.frame.setVisible(true);
                window.startSimulation();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public DispatchSystemUI(SimulationEngine engine) {
        this.engine = engine;
        initialize();
    }

    private void initialize() {
        engine.setup();

        frame = new JFrame();
        frame.setTitle("Dispatch System - Map Visualization");
        frame.setBounds(50, 50, WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new BorderLayout(0, 0));

        JSplitPane splitPane = new JSplitPane();
        splitPane.setResizeWeight(0.7);
        frame.getContentPane().add(splitPane, BorderLayout.CENTER);

        mapPanel = new MapPanel(engine.getFireStations(), engine.getActiveIncidents());
        splitPane.setLeftComponent(mapPanel);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        
        String[] columns = {"ID", "Station", "Status", "Duration"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(300, 400));

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.DIALOG, Font.PLAIN, 14));
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setPreferredSize(new Dimension(300, 200));

        JSplitPane verticalSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tableScroll, logScroll);
        verticalSplit.setResizeWeight(0.7);
        verticalSplit.setDividerSize(8);
        verticalSplit.setOneTouchExpandable(true);

        splitPane.setRightComponent(verticalSplit);
    }

    private void startSimulation() {
        Timer timer = new Timer(SIMULATION_TICK_MS, new ActionListener() {
            private int counter = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                counter++;
                updateLogs();

                if (counter % 10 == 0) {
                    engine.tick();
                    updateTable();
                }

                mapPanel.repaint();
            }
        });
        timer.start();
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        List<Truck> trucks = engine.getAllTrucks(); 
        for (Truck t : trucks) {
            Object[] row = {
                t.getTruckId(),
                t.getTruckFireStation().getName(),
                t.getTruckState().toString(), 
                t.getElapsedTime()
            };
            tableModel.addRow(row);
        }
    }

    private void updateLogs() {
        List<String> newLogs = com.dispatchsystem.app.UILogAppender.consumeLogs();
        for (String log : newLogs) {
            logArea.append(log + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        }
    }
}