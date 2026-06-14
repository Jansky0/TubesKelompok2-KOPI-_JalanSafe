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
        WelcomeFrame newFrame = new WelcomeFrame();
        newFrame.addStartListener(new WelcomeStartListener());
        newFrame.addAdminAccessListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                closeAllFramesExcept(null);
                AdminController adminController = new AdminController(() -> {
                    showWelcome();
                });
                adminController.start();
            }
        });
        newFrame.setVisible(true);
        closeAllFramesExcept(newFrame);
        welcomeFrame = newFrame;
    }

    public void showLogin() {
        MasukinNikFrame newFrame = new MasukinNikFrame();
        newFrame.addMasukListener(new LoginMasukListener());
        newFrame.addBatalListener(new LoginBatalListener());
        newFrame.setVisible(true);
        closeAllFramesExcept(newFrame);
        loginFrame = newFrame;
    }

    public void showMenu() {
        com.jalansafe.MainApp.log("showMenu() called");
        try {
            MenuFrame newFrame = new MenuFrame();
            com.jalansafe.MainApp.log("showMenu: MenuFrame instantiated");
            
            // Refresh citizen points from DB
            activeWarga = wargaModel.getOrCreateWarga(activeWarga.getNik());
            com.jalansafe.MainApp.log("showMenu: warga refreshed: points=" + activeWarga.getTotalPoin());
            newFrame.setWargaInfo(activeWarga.getNik(), activeWarga.getTotalPoin());
            
            newFrame.addLaporanListener(new MenuLaporanListener());
            newFrame.addLihatListener(new MenuLihatListener());
            newFrame.addBazaarListener(new MenuBazaarListener());
            newFrame.addKeluarListener(new MenuKeluarListener());
            newFrame.setVisible(true);
            com.jalansafe.MainApp.log("showMenu: MenuFrame setVisible(true)");
            closeAllFramesExcept(newFrame);
            menuFrame = newFrame;
        } catch (Throwable t) {
            com.jalansafe.MainApp.log("showMenu: Exception/Error caught: " + t.getMessage());
            java.io.StringWriter sw = new java.io.StringWriter();
            t.printStackTrace(new java.io.PrintWriter(sw));
            com.jalansafe.MainApp.log(sw.toString());
            throw t;
        }
    }

    public void showLaporan() {
        LaporanFrame newFrame = new LaporanFrame();
        newFrame.setNikInfo(activeWarga.getNik());
        newFrame.addKirimListener(new LaporanKirimListener());
        newFrame.addKembaliListener(new LaporanKembaliListener());
        newFrame.setVisible(true);
        closeAllFramesExcept(newFrame);
        laporanFrame = newFrame;
    }

    public void showLihat() {
        LihatFrame newFrame = new LihatFrame();
        newFrame.setNikInfo(activeWarga.getNik());
        
        // Load table data
        ArrayList<Laporan> data = laporanModel.ambilSemuaByNik(activeWarga.getNik());
        newFrame.setTabelData(data);
        
        newFrame.addRefreshListener(new LihatRefreshListener());
        newFrame.addKembaliListener(new LihatKembaliListener());
        newFrame.setVisible(true);
        closeAllFramesExcept(newFrame);
        lihatFrame = newFrame;
    }

    public void showBazaar() {
        BazaarFrame newFrame = new BazaarFrame();
        
        // Refresh points
        activeWarga = wargaModel.getOrCreateWarga(activeWarga.getNik());
        newFrame.setWargaInfo(activeWarga.getNik(), activeWarga.getTotalPoin());
        
        newFrame.addRedeemItem1Listener(new BazaarRedeemListener("Voucher Pulsa Rp 10.000", 10));
        newFrame.addRedeemItem2Listener(new BazaarRedeemListener("Voucher Belanja Rp 25.000", 25));
        newFrame.addRedeemItem3Listener(new BazaarRedeemListener("Tumbler Eksklusif JalanSafe", 50));
        newFrame.addRedeemItem4Listener(new BazaarRedeemListener("Kaos Premium JalanSafe", 100));
        newFrame.addKembaliListener(new BazaarKembaliListener());
        newFrame.setVisible(true);
        closeAllFramesExcept(newFrame);
        bazaarFrame = newFrame;
    }

    private void closeAllFramesExcept(javax.swing.JFrame keepFrame) {
        if (welcomeFrame != null && welcomeFrame != keepFrame) {
            welcomeFrame.stopBlinking();
            welcomeFrame.dispose();
            welcomeFrame = null;
        }
        if (loginFrame != null && loginFrame != keepFrame) {
            loginFrame.dispose();
            loginFrame = null;
        }
        if (menuFrame != null && menuFrame != keepFrame) {
            menuFrame.dispose();
            menuFrame = null;
        }
        if (laporanFrame != null && laporanFrame != keepFrame) {
            laporanFrame.dispose();
            laporanFrame = null;
        }
        if (lihatFrame != null && lihatFrame != keepFrame) {
            lihatFrame.dispose();
            lihatFrame = null;
        }
        if (bazaarFrame != null && bazaarFrame != keepFrame) {
            bazaarFrame.dispose();
            bazaarFrame = null;
        }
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
            com.jalansafe.MainApp.log("LoginMasukListener.actionPerformed: nik=" + nik + ", len=" + (nik == null ? 0 : nik.length()));
            if (nik.isEmpty()) {
                loginFrame.setErrorText("Silakan masukkan NIK Anda terlebih dahulu!");
                return;
            }
            if (nik.length() != 16) {
                loginFrame.setErrorText("NIK harus terdiri dari 16 digit!");
                return;
            }

            try {
                com.jalansafe.MainApp.log("LoginMasukListener: calling wargaModel.getOrCreateWarga(" + nik + ")");
                activeWarga = wargaModel.getOrCreateWarga(nik);
                com.jalansafe.MainApp.log("LoginMasukListener: warga retrieved successfully: nik=" + activeWarga.getNik() + ", points=" + activeWarga.getTotalPoin());
                showMenu();
            } catch (Exception ex) {
                com.jalansafe.MainApp.log("LoginMasukListener: exception caught: " + ex.getMessage());
                java.io.StringWriter sw = new java.io.StringWriter();
                ex.printStackTrace(new java.io.PrintWriter(sw));
                com.jalansafe.MainApp.log(sw.toString());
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
