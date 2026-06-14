package com.jalansafe.view;

import com.jalansafe.model.Laporan;
import com.jalansafe.model.Warga;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class AdminFrame extends javax.swing.JFrame {

    private ArrayList<Laporan> verifikasiList = new ArrayList<>();
    private ArrayList<Laporan> monitoringList = new ArrayList<>();
    private ArrayList<Warga> wargaList = new ArrayList<>();

    public AdminFrame() {
        initComponents();
        initCustomLogic();
    }

    private void initCustomLogic() {
        getContentPane().setBackground(KioskStyle.COLOR_BACKGROUND);

        KioskStyle.styleButton(btnKeluar, KioskStyle.COLOR_ACCENT_RED, java.awt.Color.WHITE, KioskStyle.FONT_BODY_LARGE);
        KioskStyle.styleButton(btnSetuju, KioskStyle.COLOR_SUCCESS_GREEN, java.awt.Color.WHITE, KioskStyle.FONT_BODY_BOLD);
        KioskStyle.styleButton(btnTolak, KioskStyle.COLOR_ACCENT_RED, java.awt.Color.WHITE, KioskStyle.FONT_BODY_BOLD);
        KioskStyle.styleButton(btnDaftarKontraktor, KioskStyle.COLOR_PRIMARY_BLUE, java.awt.Color.WHITE, KioskStyle.FONT_BODY_BOLD);

        txtNamaPerusahaan.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        txtRegUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        txtRegPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));

        // Style JTables
        styleTable(tblVerifikasi, scrollPaneVerifikasi, new int[]{50, 150, 365, 150});
        styleTable(tblMonitoring, scrollPaneMonitoring, new int[]{40, 130, 110, 130, 110, 70, 135});
        styleTable(tblWarga, scrollPaneWarga, new int[]{370, 370});
    }

    private void styleTable(JTable table, JScrollPane scrollPane, int[] colWidths) {
        table.setFont(new java.awt.Font("Inter", 0, 13));
        table.setRowHeight(32);
        table.setGridColor(new java.awt.Color(230, 230, 230));
        table.getTableHeader().setReorderingAllowed(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(KioskStyle.FONT_BODY_BOLD);
        header.setBackground(KioskStyle.COLOR_PRIMARY_BLUE);
        header.setForeground(java.awt.Color.WHITE);
        header.setPreferredSize(new Dimension(100, 36));

        for (int i = 0; i < colWidths.length; i++) {
            if (i < table.getColumnModel().getColumnCount()) {
                table.getColumnModel().getColumn(i).setPreferredWidth(colWidths[i]);
            }
        }

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

        scrollPane.setBorder(BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1, true));
    }

    // Tab 1: Verifikasi Laporan Methods
    public void setVerifikasiTabelData(ArrayList<Laporan> list) {
        this.verifikasiList = list;
        DefaultTableModel model = (DefaultTableModel) tblVerifikasi.getModel();
        model.setRowCount(0);
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm");

        for (Laporan lap : list) {
            // Only show reports with pending verification status
            if ("Menunggu".equalsIgnoreCase(lap.getStatus()) || "Menunggu Verifikasi".equalsIgnoreCase(lap.getStatus())) {
                String formattedDate = (lap.getTanggal() != null) ? dateFormat.format(lap.getTanggal()) : "-";
                model.addRow(new Object[]{
                        lap.getId(),
                        lap.getJalan(),
                        lap.getDeskripsi(),
                        formattedDate
                });
            }
        }
    }

    public Integer getSelectedVerifikasiId() {
        int selectedRow = tblVerifikasi.getSelectedRow();
        if (selectedRow == -1) return null;
        return (Integer) tblVerifikasi.getValueAt(selectedRow, 0);
    }

    // Tab 2: Monitoring Proyek Methods
    public void setMonitoringTabelData(ArrayList<Laporan> list) {
        this.monitoringList = list;
        DefaultTableModel model = (DefaultTableModel) tblMonitoring.getModel();
        model.setRowCount(0);
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm");

        // Custom status color renderer for Monitoring
        tblMonitoring.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setHorizontalAlignment(JLabel.CENTER);
                label.setFont(KioskStyle.FONT_BODY_BOLD);
                
                String status = (String) value;
                if (status != null) {
                    switch (status) {
                        case "Selesai":
                            label.setForeground(KioskStyle.COLOR_SUCCESS_GREEN);
                            break;
                        case "Sedang Dikerjakan":
                        case "Diproses":
                            label.setForeground(KioskStyle.COLOR_WARNING_YELLOW);
                            break;
                        case "Terverifikasi":
                            label.setForeground(KioskStyle.COLOR_ACCENT_BLUE);
                            break;
                        case "Ditolak":
                            label.setForeground(KioskStyle.COLOR_ACCENT_RED);
                            break;
                        default:
                            label.setForeground(KioskStyle.COLOR_TEXT_MUTED);
                            break;
                    }
                }
                return label;
            }
        });

        for (Laporan lap : list) {
            String formattedDate = (lap.getTanggal() != null) ? dateFormat.format(lap.getTanggal()) : "-";
            String pelaksana = (lap.getNamaPerusahaan() != null) ? lap.getNamaPerusahaan() : "-";
            String estimasi = (lap.getEstimasiHari() != null) ? lap.getEstimasiHari() + " Hari" : "-";
            String catatan = (lap.getCatatanKontraktor() != null) ? lap.getCatatanKontraktor() : "-";
            
            model.addRow(new Object[]{
                    lap.getId(),
                    lap.getJalan(),
                    lap.getStatus(),
                    formattedDate,
                    pelaksana,
                    estimasi,
                    catatan
            });
        }
    }

    // Tab 3: Daftar Warga Methods
    public void setWargaTabelData(ArrayList<Warga> list) {
        this.wargaList = list;
        DefaultTableModel model = (DefaultTableModel) tblWarga.getModel();
        model.setRowCount(0);

        for (Warga w : list) {
            model.addRow(new Object[]{
                    w.getNik(),
                    w.getTotalPoin() + " Poin"
            });
        }
    }

    // Tab 4: Registrasi Kontraktor Methods
    public String getNamaPerusahaan() {
        return txtNamaPerusahaan.getText().trim();
    }

    public String getRegUsername() {
        return txtRegUsername.getText().trim();
    }

    public String getRegPassword() {
        return txtRegPassword.getText().trim();
    }

    public void setRegErrorText(String text) {
        lblRegError.setText(text);
    }

    public void clearRegForm() {
        txtNamaPerusahaan.setText("");
        txtRegUsername.setText("");
        txtRegPassword.setText("");
        lblRegError.setText(" ");
    }

    // Listeners registrations
    public void addVerifikasiSetujuListener(ActionListener listener) {
        btnSetuju.addActionListener(listener);
    }

    public void addVerifikasiTolakListener(ActionListener listener) {
        btnTolak.addActionListener(listener);
    }

    public void addDaftarKontraktorListener(ActionListener listener) {
        btnDaftarKontraktor.addActionListener(listener);
    }

    public void addKeluarListener(ActionListener listener) {
        btnKeluar.addActionListener(listener);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblHeaderTitle = new javax.swing.JLabel();
        lblHeaderSub = new javax.swing.JLabel();
        tabbedPane = new javax.swing.JTabbedPane();
        panelVerifikasi = new javax.swing.JPanel();
        scrollPaneVerifikasi = new javax.swing.JScrollPane();
        tblVerifikasi = new javax.swing.JTable();
        btnSetuju = new javax.swing.JButton();
        btnTolak = new javax.swing.JButton();
        panelMonitoring = new javax.swing.JPanel();
        scrollPaneMonitoring = new javax.swing.JScrollPane();
        tblMonitoring = new javax.swing.JTable();
        panelWarga = new javax.swing.JPanel();
        scrollPaneWarga = new javax.swing.JScrollPane();
        tblWarga = new javax.swing.JTable();
        panelRegistrasi = new javax.swing.JPanel();
        lblRegTitle = new javax.swing.JLabel();
        lblNamaPerusahaan = new javax.swing.JLabel();
        txtNamaPerusahaan = new javax.swing.JTextField();
        lblRegUsername = new javax.swing.JLabel();
        txtRegUsername = new javax.swing.JTextField();
        lblRegPassword = new javax.swing.JLabel();
        txtRegPassword = new javax.swing.JTextField();
        btnDaftarKontraktor = new javax.swing.JButton();
        lblRegError = new javax.swing.JLabel();
        btnKeluar = new javax.swing.JButton();
        lblFooter = new javax.swing.JLabel();
        lblKioskId = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("JalanSafe - Dashboard Admin");
        setResizable(false);
        getContentPane().setLayout(null);

        headerPanel.setBackground(new java.awt.Color(13, 71, 161));

        lblHeaderTitle.setFont(new java.awt.Font("Outfit", 1, 28)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblHeaderTitle.setText("JalanSafe");
        headerPanel.add(lblHeaderTitle);

        lblHeaderSub.setFont(new java.awt.Font("Inter", 1, 12)); // NOI18N
        lblHeaderSub.setForeground(new java.awt.Color(144, 202, 249));
        lblHeaderSub.setText("DASHBOARD ADMINISTRATOR DINAS BINA MARGA");
        headerPanel.add(lblHeaderSub);

        getContentPane().add(headerPanel);
        headerPanel.setBounds(0, 0, 800, 70);

        tabbedPane.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N

        panelVerifikasi.setLayout(null);

        tblVerifikasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Lokasi Jalan", "Deskripsi Laporan", "Tanggal Lapor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneVerifikasi.setViewportView(tblVerifikasi);

        panelVerifikasi.add(scrollPaneVerifikasi);
        scrollPaneVerifikasi.setBounds(10, 10, 715, 250);

        btnSetuju.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N
        btnSetuju.setText("Setujui / Verifikasi");
        panelVerifikasi.add(btnSetuju);
        btnSetuju.setBounds(360, 275, 170, 45);

        btnTolak.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N
        btnTolak.setText("Tolak Laporan");
        panelVerifikasi.add(btnTolak);
        btnTolak.setBounds(550, 275, 170, 45);

        tabbedPane.addTab("Verifikasi Laporan", panelVerifikasi);

        panelMonitoring.setLayout(null);

        tblMonitoring.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Lokasi Jalan", "Status", "Tanggal", "Pelaksana", "Estimasi (Hari)", "Catatan Mitra"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneMonitoring.setViewportView(tblMonitoring);

        panelMonitoring.add(scrollPaneMonitoring);
        scrollPaneMonitoring.setBounds(10, 10, 715, 310);

        tabbedPane.addTab("Monitoring Proyek", panelMonitoring);

        panelWarga.setLayout(null);

        tblWarga.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NIK Pelapor", "Total Poin Warga"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneWarga.setViewportView(tblWarga);

        panelWarga.add(scrollPaneWarga);
        scrollPaneWarga.setBounds(10, 10, 715, 310);

        tabbedPane.addTab("Daftar Warga & Poin", panelWarga);

        panelRegistrasi.setLayout(null);

        lblRegTitle.setFont(new java.awt.Font("Outfit", 1, 18)); // NOI18N
        lblRegTitle.setForeground(new java.awt.Color(13, 71, 161));
        lblRegTitle.setText("Formulir Pendaftaran Mitra Kontraktor Baru");
        panelRegistrasi.add(lblRegTitle);
        lblRegTitle.setBounds(30, 15, 400, 25);

        lblNamaPerusahaan.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        lblNamaPerusahaan.setText("Nama Perusahaan Kontraktor:");
        panelRegistrasi.add(lblNamaPerusahaan);
        lblNamaPerusahaan.setBounds(30, 55, 250, 20);

        txtNamaPerusahaan.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        panelRegistrasi.add(txtNamaPerusahaan);
        txtNamaPerusahaan.setBounds(30, 80, 350, 35);

        lblRegUsername.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        lblRegUsername.setText("Username Akses:");
        panelRegistrasi.add(lblRegUsername);
        lblRegUsername.setBounds(30, 130, 250, 20);

        txtRegUsername.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        panelRegistrasi.add(txtRegUsername);
        txtRegUsername.setBounds(30, 155, 350, 35);

        lblRegPassword.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        lblRegPassword.setText("Password Akses:");
        panelRegistrasi.add(lblRegPassword);
        lblRegPassword.setBounds(30, 205, 250, 20);

        txtRegPassword.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        panelRegistrasi.add(txtRegPassword);
        txtRegPassword.setBounds(30, 230, 350, 35);

        btnDaftarKontraktor.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N
        btnDaftarKontraktor.setText("Daftarkan Mitra Kerja");
        panelRegistrasi.add(btnDaftarKontraktor);
        btnDaftarKontraktor.setBounds(30, 280, 200, 40);

        lblRegError.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        lblRegError.setForeground(new java.awt.Color(211, 47, 47));
        lblRegError.setText(" ");
        panelRegistrasi.add(lblRegError);
        lblRegError.setBounds(250, 290, 450, 20);

        tabbedPane.addTab("Registrasi Mitra Kontraktor", panelRegistrasi);

        getContentPane().add(tabbedPane);
        tabbedPane.setBounds(30, 90, 740, 370);

        btnKeluar.setFont(new java.awt.Font("Inter", 1, 16)); // NOI18N
        btnKeluar.setText("KELUAR DASHBOARD");
        getContentPane().add(btnKeluar);
        btnKeluar.setBounds(30, 475, 220, 45);

        lblFooter.setFont(new java.awt.Font("Inter", 0, 12)); // NOI18N
        lblFooter.setForeground(new java.awt.Color(117, 117, 117));
        lblFooter.setText("© 2026 JalanSafe Kiosk. Layanan Mandiri Warga.");
        getContentPane().add(lblFooter);
        lblFooter.setBounds(20, 540, 400, 20);

        lblKioskId.setFont(new java.awt.Font("Inter", 1, 12)); // NOI18N
        lblKioskId.setForeground(new java.awt.Color(13, 71, 161));
        lblKioskId.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblKioskId.setText("KIOSK-ID: JLS-01");
        getContentPane().add(lblKioskId);
        lblKioskId.setBounds(640, 540, 140, 20);

        setSize(new java.awt.Dimension(816, 619));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new AdminFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDaftarKontraktor;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnSetuju;
    private javax.swing.JButton btnTolak;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblHeaderSub;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblKioskId;
    private javax.swing.JLabel lblNamaPerusahaan;
    private javax.swing.JLabel lblRegError;
    private javax.swing.JLabel lblRegPassword;
    private javax.swing.JLabel lblRegTitle;
    private javax.swing.JLabel lblRegUsername;
    private javax.swing.JPanel panelMonitoring;
    private javax.swing.JPanel panelRegistrasi;
    private javax.swing.JPanel panelVerifikasi;
    private javax.swing.JPanel panelWarga;
    private javax.swing.JScrollPane scrollPaneMonitoring;
    private javax.swing.JScrollPane scrollPaneVerifikasi;
    private javax.swing.JScrollPane scrollPaneWarga;
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JTable tblMonitoring;
    private javax.swing.JTable tblVerifikasi;
    private javax.swing.JTable tblWarga;
    private javax.swing.JTextField txtNamaPerusahaan;
    private javax.swing.JTextField txtRegPassword;
    private javax.swing.JTextField txtRegUsername;
    // End of variables declaration//GEN-END:variables
}
