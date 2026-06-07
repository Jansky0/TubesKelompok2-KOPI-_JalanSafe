package com.jalansafe.model;

import java.sql.*;

public class WargaModel {
    private Connection conn;

    private void tryConnect() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_jalansafe?serverTimezone=Asia/Jakarta";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (SQLException e) {
            // Keep conn null if connection failed
        }
    }

    public WargaModel() {
        tryConnect();
    }

    public Warga getOrCreateWarga(String nik) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!\nPastikan MySQL di XAMPP/lampp sudah AKTIF dan database 'db_jalansafe' sudah dibuat.");
            }
        }
        String selectSql = "SELECT * FROM warga WHERE nik = ?";
        String insertSql = "INSERT INTO warga (nik, total_poin) VALUES (?, 0)";
        
        try {
            try (PreparedStatement stmt = conn.prepareStatement(selectSql)) {
                stmt.setString(1, nik);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        return new Warga(rs.getString("nik"), rs.getInt("total_poin"));
                    }
                }
            }
            
            try (PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                stmt.setString(1, nik);
                stmt.executeUpdate();
                return new Warga(nik, 0);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Terjadi kesalahan SQL: " + e.getMessage());
        }
    }

    public boolean tambahPoin(String nik, int poin) {
        if (conn == null) {
            tryConnect();
            if (conn == null) return false;
        }
        String sql = "UPDATE warga SET total_poin = total_poin + ? WHERE nik = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, poin);
            stmt.setString(2, nik);
            int updated = stmt.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean tukarPoin(String nik, int cost) {
        if (conn == null) {
            tryConnect();
            if (conn == null) return false;
        }
        String checkSql = "SELECT total_poin FROM warga WHERE nik = ?";
        String updateSql = "UPDATE warga SET total_poin = total_poin - ? WHERE nik = ?";
        
        try {
            int currentPoin = 0;
            try (PreparedStatement stmt1 = conn.prepareStatement(checkSql)) {
                stmt1.setString(1, nik);
                try (ResultSet rs = stmt1.executeQuery()) {
                    if (rs.next()) {
                        currentPoin = rs.getInt("total_poin");
                    } else {
                        return false;
                    }
                }
            }
            
            if (currentPoin < cost) {
                return false;
            }
            
            try (PreparedStatement stmt2 = conn.prepareStatement(updateSql)) {
                stmt2.setInt(1, cost);
                stmt2.setString(2, nik);
                int updated = stmt2.executeUpdate();
                return updated > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
