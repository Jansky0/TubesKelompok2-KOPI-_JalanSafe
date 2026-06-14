package com.jalansafe.model;

import java.sql.Timestamp;

public class Laporan {
    private int id;
    private String nik;
    private String jalan;
    private String deskripsi;
    private String status;
    private Timestamp tanggal;
    
    // New fields for contractor workflow
    private Integer idKontraktor;
    private String namaPerusahaan;
    private Integer estimasiHari;
    private String catatanKontraktor;

    // Original constructor
    public Laporan(int id, String nik, String jalan, String deskripsi, String status, Timestamp tanggal) {
        this.id = id;
        this.nik = nik;
        this.jalan = jalan;
        this.deskripsi = deskripsi;
        this.status = status;
        this.tanggal = tanggal;
    }

    // Extended constructor for contractor workflow
    public Laporan(int id, String nik, String jalan, String deskripsi, String status, Timestamp tanggal, 
                   Integer idKontraktor, String namaPerusahaan, Integer estimasiHari, String catatanKontraktor) {
        this.id = id;
        this.nik = nik;
        this.jalan = jalan;
        this.deskripsi = deskripsi;
        this.status = status;
        this.tanggal = tanggal;
        this.idKontraktor = idKontraktor;
        this.namaPerusahaan = namaPerusahaan;
        this.estimasiHari = estimasiHari;
        this.catatanKontraktor = catatanKontraktor;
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

    public Integer getIdKontraktor() {
        return idKontraktor;
    }

    public void setIdKontraktor(Integer idKontraktor) {
        this.idKontraktor = idKontraktor;
    }

    public String getNamaPerusahaan() {
        return namaPerusahaan;
    }

    public void setNamaPerusahaan(String namaPerusahaan) {
        this.namaPerusahaan = namaPerusahaan;
    }

    public Integer getEstimasiHari() {
        return estimasiHari;
    }

    public void setEstimasiHari(Integer estimasiHari) {
        this.estimasiHari = estimasiHari;
    }

    public String getCatatanKontraktor() {
        return catatanKontraktor;
    }

    public void setCatatanKontraktor(String catatanKontraktor) {
        this.catatanKontraktor = catatanKontraktor;
    }
}
