package com.jalansafe.controller;

import com.jalansafe.model.Warga;
import com.jalansafe.model.WargaModel;
import com.jalansafe.model.Laporan;
import com.jalansafe.model.LaporanModel;
import com.jalansafe.view.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;

public class JalanSafeController {
    private WargaModel wargaModel;
    private LaporanModel laporanModel;
    
    // Frames
    private WelcomeFrame welcomeFrame;
    private MasukinNikFrame loginFrame;
    private MenuFrame menuFrame;
    private LaporanFrame laporanFrame;
    private LihatFrame lihatFrame;
    private BazaarFrame bazaarFrame;

    // Active session citizen
    private Warga activeWarga;

    public JalanSafeController() {
        this.wargaModel = new WargaModel();
        this.laporanModel = new LaporanModel();
    }

    public void start() {
        showWelcome();
    }

    // --- NAVIGATION METHODS ---

    public void showWelcome() {
        closeAllFrames();
        welcomeFrame = new WelcomeFrame();
        welcomeFrame.addStartListener(new WelcomeStartListener());
        welcomeFrame.setVisible(true);
    }

    public void showLogin() {
        closeAllFrames();
        loginFrame = new MasukinNikFrame();
        loginFrame.addMasukListener(new LoginMasukListener());
        loginFrame.addBatalListener(new LoginBatalListener());
        loginFrame.setVisible(true);
    }

    public void showMenu() {
        closeAllFrames();
        menuFrame = new MenuFrame();
        
        // Refresh citizen points from DB
        activeWarga = wargaModel.getOrCreateWarga(activeWarga.getNik());
        menuFrame.setWargaInfo(activeWarga.getNik(), activeWarga.getTotalPoin());
        
        menuFrame.addLaporanListener(new MenuLaporanListener());
        menuFrame.addLihatListener(new MenuLihatListener());
        menuFrame.addBazaarListener(new MenuBazaarListener());
        menuFrame.addKeluarListener(new MenuKeluarListener());
        menuFrame.setVisible(true);
    }

    public void showLaporan() {
        closeAllFrames();
        laporanFrame = new LaporanFrame();
        laporanFrame.setNikInfo(activeWarga.getNik());
        laporanFrame.addKirimListener(new LaporanKirimListener());
        laporanFrame.addKembaliListener(new LaporanKembaliListener());
        laporanFrame.setVisible(true);
    }

    public void showLihat() {
        closeAllFrames();
        lihatFrame = new LihatFrame();
        lihatFrame.setNikInfo(activeWarga.getNik());
        
        // Load table data
        ArrayList<Laporan> data = laporanModel.ambilSemuaByNik(activeWarga.getNik());
        lihatFrame.setTabelData(data);
        
        lihatFrame.addRefreshListener(new LihatRefreshListener());
        lihatFrame.addKembaliListener(new LihatKembaliListener());
        lihatFrame.setVisible(true);
    }

    public void showBazaar() {
        closeAllFrames();
        bazaarFrame = new BazaarFrame();
        
        // Refresh points
        activeWarga = wargaModel.getOrCreateWarga(activeWarga.getNik());
        bazaarFrame.setWargaInfo(activeWarga.getNik(), activeWarga.getTotalPoin());
        
        bazaarFrame.addRedeemItem1Listener(new BazaarRedeemListener("Voucher Pulsa Rp 10.000", 10));
        bazaarFrame.addRedeemItem2Listener(new BazaarRedeemListener("Voucher Belanja Rp 25.000", 25));
        bazaarFrame.addRedeemItem3Listener(new BazaarRedeemListener("Tumbler Eksklusif JalanSafe", 50));
        bazaarFrame.addRedeemItem4Listener(new BazaarRedeemListener("Kaos Premium JalanSafe", 100));
        bazaarFrame.addKembaliListener(new BazaarKembaliListener());
        bazaarFrame.setVisible(true);
    }

    private void closeAllFrames() {
        if (welcomeFrame != null) {
            welcomeFrame.stopBlinking();
            welcomeFrame.dispose();
        }
        if (loginFrame != null) loginFrame.dispose();
        if (menuFrame != null) menuFrame.dispose();
        if (laporanFrame != null) laporanFrame.dispose();
        if (lihatFrame != null) lihatFrame.dispose();
        if (bazaarFrame != null) bazaarFrame.dispose();
    }

    // --- INNER LISTENERS ---

    // Welcome Screen
    class WelcomeStartListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            showLogin();
        }
    }

    // Login Screen
    class LoginMasukListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String nik = loginFrame.getNik();
            if (nik.isEmpty()) {
                loginFrame.setErrorText("Silakan masukkan NIK Anda terlebih dahulu!");
                return;
            }
            if (nik.length() < 4) {
                loginFrame.setErrorText("NIK terlalu pendek! Minimal 4 digit.");
                return;
            }

            try {
                activeWarga = wargaModel.getOrCreateWarga(nik);
                showMenu();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(loginFrame, 
                        ex.getMessage(), 
                        "Koneksi Database Gagal", 
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    class LoginBatalListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showWelcome();
        }
    }

    // Menu Screen
    class MenuLaporanListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showLaporan();
        }
    }

    class MenuLihatListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showLihat();
        }
    }

    class MenuBazaarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showBazaar();
        }
    }

    class MenuKeluarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int confirm = JOptionPane.showConfirmDialog(menuFrame, 
                    "Apakah Anda yakin ingin keluar?", "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                activeWarga = null;
                showWelcome();
            }
        }
    }

    // Laporan Screen
    class LaporanKirimListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String jalan = laporanFrame.getJalan();
            String deskripsi = laporanFrame.getDeskripsi();

            if (jalan.isEmpty() || deskripsi.isEmpty()) {
                laporanFrame.setErrorText("Semua field formulir harus diisi!");
                return;
            }

            boolean success = laporanModel.simpanLaporan(activeWarga.getNik(), jalan, deskripsi);
            if (success) {
                // Award points
                wargaModel.tambahPoin(activeWarga.getNik(), 10);
                
                JOptionPane.showMessageDialog(laporanFrame, 
                        "Laporan Berhasil Dikirim!\nAnda mendapatkan tambahan +10 Poin.", 
                        "Sukses", 
                        JOptionPane.INFORMATION_MESSAGE);
                
                showMenu();
            } else {
                laporanFrame.setErrorText("Gagal mengirim laporan. Terjadi kesalahan database.");
            }
        }
    }

    class LaporanKembaliListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showMenu();
        }
    }

    // Lihat Screen
    class LihatRefreshListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            ArrayList<Laporan> data = laporanModel.ambilSemuaByNik(activeWarga.getNik());
            lihatFrame.setTabelData(data);
        }
    }

    class LihatKembaliListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showMenu();
        }
    }

    // Bazaar Screen
    class BazaarKembaliListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showMenu();
        }
    }

    class BazaarRedeemListener implements ActionListener {
        private String itemName;
        private int cost;

        public BazaarRedeemListener(String itemName, int cost) {
            this.itemName = itemName;
            this.cost = cost;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // Refresh warga points
            activeWarga = wargaModel.getOrCreateWarga(activeWarga.getNik());
            if (activeWarga.getTotalPoin() < cost) {
                JOptionPane.showMessageDialog(bazaarFrame, 
                        "Poin Anda tidak mencukupi untuk menukarkan " + itemName + ".\nSilakan kirim laporan jalan rusak terlebih dahulu untuk menambah poin Anda (+10 poin/laporan)!", 
                        "Poin Tidak Cukup", 
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(bazaarFrame, 
                    "Apakah Anda yakin ingin menukarkan " + cost + " poin untuk " + itemName + "?", 
                    "Konfirmasi Penukaran", 
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = wargaModel.tukarPoin(activeWarga.getNik(), cost);
                if (success) {
                    String voucherCode = generateVoucherCode();
                    JOptionPane.showMessageDialog(bazaarFrame, 
                            "Penukaran Berhasil!\n\nHadiah: " + itemName + "\nKode Voucher: " + voucherCode + "\n\nSimpan kode ini dan tunjukkan kepada petugas JalanSafe untuk pengambilan hadiah.", 
                            "Transaksi Sukses", 
                            JOptionPane.INFORMATION_MESSAGE);

                    // Refresh points display
                    activeWarga = wargaModel.getOrCreateWarga(activeWarga.getNik());
                    bazaarFrame.setWargaInfo(activeWarga.getNik(), activeWarga.getTotalPoin());
                } else {
                    JOptionPane.showMessageDialog(bazaarFrame, 
                            "Gagal melakukan transaksi penukaran. Silakan coba lagi.", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        private String generateVoucherCode() {
            String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
            StringBuilder code = new StringBuilder("JS-");
            Random rnd = new Random();
            for (int i = 0; i < 4; i++) {
                code.append(chars.charAt(rnd.nextInt(chars.length())));
            }
            code.append("-");
            for (int i = 0; i < 4; i++) {
                code.append(chars.charAt(rnd.nextInt(chars.length())));
            }
            return code.toString();
        }
    }
}
