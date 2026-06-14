package com.jalansafe.controller;

import com.jalansafe.model.*;
import com.jalansafe.view.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AdminController {
    private AdminModel adminModel;
    private KontraktorModel contractorModel;

    // Frames
    private LoginPetugasFrame loginFrame;
    private AdminFrame adminFrame;
    private KontraktorFrame contractorFrame;

    // Active session profiles
    private Admin activeAdmin;
    private Kontraktor activeContractor;

    // Callback to return to the citizen kiosk main screen
    private Runnable onBackToKiosk;

    public AdminController(Runnable onBackToKiosk) {
        this.adminModel = new AdminModel();
        this.contractorModel = new KontraktorModel();
        this.onBackToKiosk = onBackToKiosk;
    }

    public void start() {
        showLogin();
    }

    // --- NAVIGATION ---

    public void showLogin() {
        closeAllFrames();
        loginFrame = new LoginPetugasFrame();
        loginFrame.addLoginListener(new LoginListener());
        loginFrame.addKembaliListener(new KembaliKioskListener());
        loginFrame.setVisible(true);
    }

    public void showAdminDashboard() {
        closeAllFrames();
        adminFrame = new AdminFrame();
        
        // Load initial data
        refreshAdminTables();

        adminFrame.addVerifikasiSetujuListener(new VerifikasiSetujuListener());
        adminFrame.addVerifikasiTolakListener(new VerifikasiTolakListener());
        adminFrame.addDaftarKontraktorListener(new DaftarKontraktorListener());
        adminFrame.addKeluarListener(new KeluarDashboardListener());
        adminFrame.setVisible(true);
    }

    public void showContractorDashboard() {
        closeAllFrames();
        contractorFrame = new KontraktorFrame();
        contractorFrame.setKontraktorInfo(activeContractor.getNamaPerusahaan());

        // Load initial data
        refreshContractorTables();

        contractorFrame.addKlaimListener(new ContractorKlaimListener());
        contractorFrame.addSelesaiListener(new ContractorSelesaiListener());
        contractorFrame.addKeluarListener(new KeluarDashboardListener());
        contractorFrame.setVisible(true);
    }

    private void closeAllFrames() {
        if (loginFrame != null) loginFrame.dispose();
        if (adminFrame != null) adminFrame.dispose();
        if (contractorFrame != null) contractorFrame.dispose();
    }

    // --- ADMIN REFRESH HELPERS ---

    private void refreshAdminTables() {
        if (adminFrame == null) return;
        try {
            ArrayList<Laporan> semuaLaporan = adminModel.ambilSemuaLaporan();
            ArrayList<Warga> semuaWarga = adminModel.ambilSemuaWarga();

            adminFrame.setVerifikasiTabelData(semuaLaporan);
            adminFrame.setMonitoringTabelData(semuaLaporan);
            adminFrame.setWargaTabelData(semuaWarga);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(adminFrame, 
                    "Gagal memuat data dari database: " + ex.getMessage(), 
                    "Error Database", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- CONTRACTOR REFRESH HELPERS ---

    private void refreshContractorTables() {
        if (contractorFrame == null || activeContractor == null) return;
        try {
            ArrayList<Laporan> tersedia = contractorModel.ambilLaporanTersedia();
            ArrayList<Laporan> proyekSaya = contractorModel.ambilProyekSaya(activeContractor.getId());

            contractorFrame.setTersediaTabelData(tersedia);
            contractorFrame.setAktifTabelData(proyekSaya);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(contractorFrame, 
                    "Gagal memuat data dari database: " + ex.getMessage(), 
                    "Error Database", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- LISTENERS ---

    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String role = loginFrame.getRole();
            String username = loginFrame.getUsername();
            String password = loginFrame.getPassword();

            if (username.isEmpty() || password.isEmpty()) {
                loginFrame.setErrorText("Silakan isi Username dan Password!");
                return;
            }

            try {
                if ("Admin".equals(role)) {
                    activeAdmin = adminModel.loginAdmin(username, password);
                    if (activeAdmin != null) {
                        showAdminDashboard();
                    } else {
                        loginFrame.setErrorText("Username atau Password Admin salah!");
                    }
                } else {
                    activeContractor = contractorModel.loginKontraktor(username, password);
                    if (activeContractor != null) {
                        showContractorDashboard();
                    } else {
                        loginFrame.setErrorText("Username atau Password Kontraktor salah!");
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(loginFrame, 
                        "Koneksi database gagal: " + ex.getMessage(), 
                        "Error Koneksi", 
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    class KembaliKioskListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            closeAllFrames();
            if (onBackToKiosk != null) {
                onBackToKiosk.run();
            }
        }
    }

    class KeluarDashboardListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int confirm = JOptionPane.showConfirmDialog(
                    e.getSource() == adminFrame ? adminFrame : contractorFrame,
                    "Apakah Anda yakin ingin keluar?",
                    "Konfirmasi Keluar",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                activeAdmin = null;
                activeContractor = null;
                showLogin();
            }
        }
    }

    // --- ADMIN ACTIONS LISTENERS ---

    class VerifikasiSetujuListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Integer selectedId = adminFrame.getSelectedVerifikasiId();
            if (selectedId == null) {
                JOptionPane.showMessageDialog(adminFrame, 
                        "Silakan pilih baris laporan terlebih dahulu pada tabel!", 
                        "Pemberitahuan", 
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(adminFrame, 
                    "Apakah Anda yakin ingin memverifikasi laporan ID #" + selectedId + "?", 
                    "Konfirmasi Verifikasi", 
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = adminModel.verifikasiLaporan(selectedId, "Terverifikasi");
                if (success) {
                    JOptionPane.showMessageDialog(adminFrame, 
                            "Laporan #" + selectedId + " berhasil diverifikasi!\nKini statusnya menjadi 'Terverifikasi' dan siap diklaim oleh Kontraktor.", 
                            "Sukses", 
                            JOptionPane.INFORMATION_MESSAGE);
                    refreshAdminTables();
                } else {
                    JOptionPane.showMessageDialog(adminFrame, "Terjadi kesalahan saat memproses data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    class VerifikasiTolakListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Integer selectedId = adminFrame.getSelectedVerifikasiId();
            if (selectedId == null) {
                JOptionPane.showMessageDialog(adminFrame, 
                        "Silakan pilih baris laporan terlebih dahulu pada tabel!", 
                        "Pemberitahuan", 
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(adminFrame, 
                    "Apakah Anda yakin ingin menolak laporan ID #" + selectedId + "?", 
                    "Konfirmasi Tolak Laporan", 
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = adminModel.verifikasiLaporan(selectedId, "Ditolak");
                if (success) {
                    JOptionPane.showMessageDialog(adminFrame, 
                            "Laporan #" + selectedId + " ditolak.", 
                            "Sukses", 
                            JOptionPane.INFORMATION_MESSAGE);
                    refreshAdminTables();
                } else {
                    JOptionPane.showMessageDialog(adminFrame, "Terjadi kesalahan saat memproses data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    class DaftarKontraktorListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String nama = adminFrame.getNamaPerusahaan();
            String user = adminFrame.getRegUsername();
            String pass = adminFrame.getRegPassword();

            if (nama.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                adminFrame.setRegErrorText("Semua field pendaftaran harus diisi!");
                return;
            }

            boolean success = adminModel.tambahKontraktor(nama, user, pass);
            if (success) {
                JOptionPane.showMessageDialog(adminFrame, 
                        "Mitra Kontraktor '" + nama + "' berhasil didaftarkan!", 
                        "Registrasi Sukses", 
                        JOptionPane.INFORMATION_MESSAGE);
                adminFrame.clearRegForm();
                refreshAdminTables(); // update monitoring or lists if needed
            } else {
                adminFrame.setRegErrorText("Gagal mendaftarkan mitra. Kemungkinan username sudah terpakai.");
            }
        }
    }

    // --- CONTRACTOR ACTIONS LISTENERS ---

    class ContractorKlaimListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Integer selectedId = contractorFrame.getSelectedTersediaId();
            if (selectedId == null) {
                JOptionPane.showMessageDialog(contractorFrame, 
                        "Silakan pilih pekerjaan yang ingin diklaim dari tabel di atas!", 
                        "Pemberitahuan", 
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String estimasiText = contractorFrame.getEstimasiHari();
            String catatan = contractorFrame.getCatatanKontraktor();

            if (estimasiText.isEmpty()) {
                contractorFrame.setKlaimErrorText("Masukkan estimasi hari pengerjaan!");
                return;
            }

            int estimasiHari = 0;
            try {
                estimasiHari = Integer.parseInt(estimasiText);
                if (estimasiHari <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                contractorFrame.setKlaimErrorText("Estimasi hari harus berupa angka bulat positif!");
                return;
            }

            if (catatan.isEmpty()) {
                contractorFrame.setKlaimErrorText("Catatan rencana kerja tidak boleh kosong!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(contractorFrame, 
                    "Klaim pekerjaan ID #" + selectedId + " dengan estimasi " + estimasiHari + " hari?", 
                    "Konfirmasi Klaim", 
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = contractorModel.klaimLaporan(selectedId, activeContractor.getId(), estimasiHari, catatan);
                if (success) {
                    JOptionPane.showMessageDialog(contractorFrame, 
                            "Pekerjaan #" + selectedId + " berhasil Anda klaim.\nSilakan cek tab 'Proyek Aktif Saya' untuk menindaklanjuti.", 
                            "Sukses Klaim", 
                            JOptionPane.INFORMATION_MESSAGE);
                    contractorFrame.clearKlaimForm();
                    refreshContractorTables();
                } else {
                    JOptionPane.showMessageDialog(contractorFrame, 
                            "Pekerjaan gagal diklaim. Kemungkinan sudah diklaim oleh kontraktor lain.", 
                            "Gagal", 
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    class ContractorSelesaiListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Integer selectedId = contractorFrame.getSelectedAktifId();
            if (selectedId == null) {
                JOptionPane.showMessageDialog(contractorFrame, 
                        "Pilih proyek aktif yang ingin Anda selesaikan dari tabel!", 
                        "Pemberitahuan", 
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(contractorFrame, 
                    "Apakah Anda yakin telah menyelesaikan perbaikan jalan pada proyek ID #" + selectedId + "?", 
                    "Konfirmasi Selesai Proyek", 
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = contractorModel.selesaikanLaporan(selectedId);
                if (success) {
                    JOptionPane.showMessageDialog(contractorFrame, 
                            "Proyek #" + selectedId + " ditandai SELESAI.\nTerima kasih atas kontribusi perbaikan fasilitas publik!", 
                            "Sukses", 
                            JOptionPane.INFORMATION_MESSAGE);
                    refreshContractorTables();
                } else {
                    JOptionPane.showMessageDialog(contractorFrame, 
                            "Terjadi kesalahan database.", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}
