package com.jalansafe.model;

import java.sql.*;
import java.util.ArrayList;

public class KontraktorModel {
    private Connection conn;

    private void tryConnect() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_jalansafe?serverTimezone=Asia/Jakarta";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (SQLException e) {
            // Keep conn null if connection failed
        }
    }

    public KontraktorModel() {
        tryConnect();
    }

    public Kontraktor loginKontraktor(String username, String password) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        String sql = "SELECT * FROM kontraktor WHERE username = ? AND password = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Kontraktor(
                        rs.getInt("id"),
                        rs.getString("nama_perusahaan"),
                        rs.getString("username"),
                        rs.getString("password")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ArrayList<Laporan> ambilLaporanTersedia() {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        ArrayList<Laporan> list = new ArrayList<>();
        String sql = "SELECT * FROM laporan WHERE (status = 'Terverifikasi' OR status = 'Menunggu') AND id_kontraktor IS NULL ORDER BY tanggal DESC";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new Laporan(
                    rs.getInt("id"),
                    rs.getString("nik"),
                    rs.getString("jalan"),
                    rs.getString("deskripsi"),
                    rs.getString("status"),
                    rs.getTimestamp("tanggal"),
                    null,
                    null,
                    null,
                    null
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<Laporan> ambilProyekSaya(int idKontraktor) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        ArrayList<Laporan> list = new ArrayList<>();
        String sql = "SELECT l.*, k.nama_perusahaan FROM laporan l " +
                     "JOIN kontraktor k ON l.id_kontraktor = k.id " +
                     "WHERE l.id_kontraktor = ? AND l.status = 'Sedang Dikerjakan' ORDER BY l.tanggal DESC";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idKontraktor);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Laporan(
                        rs.getInt("id"),
                        rs.getString("nik"),
                        rs.getString("jalan"),
                        rs.getString("deskripsi"),
                        rs.getString("status"),
                        rs.getTimestamp("tanggal"),
                        rs.getInt("id_kontraktor"),
                        rs.getString("nama_perusahaan"),
                        rs.getInt("estimasi_hari"),
                        rs.getString("catatan_kontraktor")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean klaimLaporan(int idLaporan, int idKontraktor, int estimasiHari, String catatan) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        String sql = "UPDATE laporan SET id_kontraktor = ?, estimasi_hari = ?, catatan_kontraktor = ?, status = 'Sedang Dikerjakan' WHERE id = ? AND id_kontraktor IS NULL";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idKontraktor);
            stmt.setInt(2, estimasiHari);
            stmt.setString(3, catatan);
            stmt.setInt(4, idLaporan);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean selesaikanLaporan(int idLaporan) {
        if (conn == null) {
            tryConnect();
            if (conn == null) {
                throw new RuntimeException("Koneksi database gagal!");
            }
        }
        String sql = "UPDATE laporan SET status = 'Selesai' WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idLaporan);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
