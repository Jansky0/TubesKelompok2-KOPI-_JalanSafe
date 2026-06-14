package com.jalansafe.model;

public class Kontraktor {
    private int id;
    private String namaPerusahaan;
    private String username;
    private String password;

    public Kontraktor(int id, String namaPerusahaan, String username, String password) {
        this.id = id;
        this.namaPerusahaan = namaPerusahaan;
        this.username = username;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaPerusahaan() {
        return namaPerusahaan;
    }

    public void setNamaPerusahaan(String namaPerusahaan) {
        this.namaPerusahaan = namaPerusahaan;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
