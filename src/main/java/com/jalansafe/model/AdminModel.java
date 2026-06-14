package com.jalansafe.model;

import java.sql.*;
import java.util.ArrayList;

public class AdminModel {
    private Connection conn;

    private void tryConnect() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_jalansafe?serverTimezone=Asia/Jakarta";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (SQLException e) {
            // Keep conn null if connection failed
        }
    }

    public AdminModel() {
        tryConnect();
    }

    public Admin loginAdmin(String username, String password) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Admin(rs.getInt("id"), rs.getString("username"), rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ArrayList<Laporan> ambilSemuaLaporan() {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        ArrayList<Laporan> list = new ArrayList<>();
        // Query to join reports with contractor information
        String sql = "SELECT l.*, k.nama_perusahaan FROM laporan l " +
                     "LEFT JOIN kontraktor k ON l.id_kontraktor = k.id " +
                     "ORDER BY l.tanggal DESC";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Integer idKontraktor = rs.getInt("id_kontraktor");
                if (rs.wasNull()) {
                    idKontraktor = null;
                }
                Integer estimasiHari = rs.getInt("estimasi_hari");
                if (rs.wasNull()) {
                    estimasiHari = null;
                }
                list.add(new Laporan(
                    rs.getInt("id"),
                    rs.getString("nik"),
                    rs.getString("jalan"),
                    rs.getString("deskripsi"),
                    rs.getString("status"),
                    rs.getTimestamp("tanggal"),
                    idKontraktor,
                    rs.getString("nama_perusahaan"),
                    estimasiHari,
                    rs.getString("catatan_kontraktor")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<Warga> ambilSemuaWarga() {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        ArrayList<Warga> list = new ArrayList<>();
        String sql = "SELECT * FROM warga ORDER BY total_poin DESC, NIK ASC";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new Warga(rs.getString("nik"), rs.getInt("total_poin")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean verifikasiLaporan(int idLaporan, String status) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        String sql = "UPDATE laporan SET status = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, idLaporan);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean tambahKontraktor(String namaPerusahaan, String username, String password) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        String sql = "INSERT INTO kontraktor (nama_perusahaan, username, password) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, namaPerusahaan);
            stmt.setString(2, username);
            stmt.setString(3, password);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
