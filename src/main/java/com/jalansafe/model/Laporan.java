package com.jalansafe.model;

import java.sql.Timestamp;

public class Laporan {
    private int id;
    private String nik;
    private String jalan;
    private String deskripsi;
    private String status;
    private Timestamp tanggal;

    public Laporan(int id, String nik, String jalan, String deskripsi, String status, Timestamp tanggal) {
        this.id = id;
        this.nik = nik;
        this.jalan = jalan;
        this.deskripsi = deskripsi;
        this.status = status;
        this.tanggal = tanggal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNik() {
        return nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    public String getJalan() {
        return jalan;
    }

    public void setJalan(String jalan) {
        this.jalan = jalan;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getTanggal() {
        return tanggal;
    }

    public void setTanggal(Timestamp tanggal) {
        this.tanggal = tanggal;
    }
}
