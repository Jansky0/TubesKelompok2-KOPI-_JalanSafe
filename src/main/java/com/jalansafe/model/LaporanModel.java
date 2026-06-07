package com.jalansafe.model;

import java.sql.*;
import java.util.ArrayList;

public class LaporanModel {
    private Connection conn;

    private void tryConnect() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_jalansafe?serverTimezone=Asia/Jakarta";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (SQLException e) {
            // Keep conn null if connection failed
        }
    }

    public LaporanModel() {
        tryConnect();
    }

    public boolean simpanLaporan(String nik, String jalan, String deskripsi) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!\nPastikan MySQL di XAMPP/lampp sudah AKTIF.");
            }
        }
        String sql = "INSERT INTO laporan (nik, jalan, deskripsi, status) VALUES (?, ?, ?, 'Menunggu')";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nik);
            stmt.setString(2, jalan);
            stmt.setString(3, deskripsi);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Laporan> ambilSemuaByNik(String nik) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!\nPastikan MySQL di XAMPP/lampp sudah AKTIF.");
            }
        }
        ArrayList<Laporan> list = new ArrayList<>();
        String sql = "SELECT * FROM laporan WHERE nik = ? ORDER BY tanggal DESC";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nik);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Laporan(
                        rs.getInt("id"),
                        rs.getString("nik"),
                        rs.getString("jalan"),
                        rs.getString("deskripsi"),
                        rs.getString("status"),
                        rs.getTimestamp("tanggal")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
