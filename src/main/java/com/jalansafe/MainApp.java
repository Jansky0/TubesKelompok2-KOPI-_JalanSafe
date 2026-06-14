package com.jalansafe;

import com.formdev.flatlaf.FlatLightLaf;
import com.jalansafe.controller.JalanSafeController;
import javax.swing.UIManager;

public class MainApp {
    public static void main(String[] args) {
        // Log all uncaught exceptions to error.txt
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter("error.txt", true))) {
                writer.println("=== UNCAUGHT EXCEPTION ===");
                writer.println("Thread: " + thread.getName());
                writer.println("Time: " + new java.util.Date());
                throwable.printStackTrace(writer);
                writer.println("==========================");
                writer.println();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Set up FlatLaf Look and Feel for modern premium aesthetics
        try {
            FlatLightLaf.setup();
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 10);
            UIManager.put("TextComponent.arc", 10);
            UIManager.put("TableHeader.background", new java.awt.Color(13, 71, 161));
        } catch (Exception ex) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
        }

        // Jalankan aplikasi dengan menghubungkan ke Controller utama
        JalanSafeController controller = new JalanSafeController();
        controller.start();
    }

    public static void log(String msg) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter("debug.txt", true))) {
            writer.println(new java.util.Date() + " : " + msg);
        } catch (Exception ignored) {}
    }
}
