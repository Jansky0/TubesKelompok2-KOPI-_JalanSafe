package com.jalansafe;

import com.formdev.flatlaf.FlatLightLaf;
import com.jalansafe.controller.AdminController;
import com.jalansafe.controller.JalanSafeController;
import javax.swing.UIManager;

public class AdminApp {
    public static void main(String[] args) {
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

        // Jalankan aplikasi Admin/Kontraktor standalone
        AdminController adminController = new AdminController(() -> {
            // Callback: Kembali ke Kiosk
            System.out.println("Navigasi ke Warga Kiosk...");
            JalanSafeController citizenController = new JalanSafeController();
            citizenController.start();
        });
        adminController.start();
    }
}
