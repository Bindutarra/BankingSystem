package main;

import com.formdev.flatlaf.FlatDarkLaf;
import frontend.LoginFrame;
import util.DBConnection;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Initialize Database schema and check tables
        DBConnection.initializeDatabase();

        // Setup Modern FlatLaf Dark Theme
        try {
            FlatDarkLaf.setup();
            // Customize global Swing component styling for premium aesthetics
            UIManager.put("Button.arc", 12);
            UIManager.put("Component.arc", 12);
            UIManager.put("TextComponent.arc", 12);
            UIManager.put("TableHeader.background", new java.awt.Color(41, 128, 185));
            UIManager.put("ScrollBar.thumbArc", 999);
            UIManager.put("ScrollBar.thumbTrack", new java.awt.Color(40, 40, 50));
        } catch (Exception e) {
            System.err.println("Failed to initialize FlatLaf theme. Using default L&F.");
        }

        // Global EDT error handler — prints any Swing crash to console
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> {
            System.err.println("[CRASH] Uncaught exception in thread: " + t.getName());
            e.printStackTrace();
        });

        // Start Application
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("[APP] Launching Login Window...");
                new LoginFrame();
                System.out.println("[APP] Login Window displayed successfully.");
            } catch (Exception ex) {
                System.err.println("[APP] Failed to launch LoginFrame:");
                ex.printStackTrace();
                System.exit(1);
            }
        });
    }
}