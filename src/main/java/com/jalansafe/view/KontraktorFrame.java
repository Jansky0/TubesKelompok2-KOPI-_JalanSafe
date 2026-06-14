package com.jalansafe.view;

import com.jalansafe.model.Laporan;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class KontraktorFrame extends javax.swing.JFrame {

    private ArrayList<Laporan> tersediaList = new ArrayList<>();
    private ArrayList<Laporan> aktifList = new ArrayList<>();

    public KontraktorFrame() {
        initComponents();
        initCustomLogic();
    }

    private void initCustomLogic() {
        getContentPane().setBackground(KioskStyle.COLOR_BACKGROUND);

        KioskStyle.styleButton(btnKeluar, KioskStyle.COLOR_ACCENT_RED, java.awt.Color.WHITE, KioskStyle.FONT_BODY_LARGE);
        KioskStyle.styleButton(btnKlaim, KioskStyle.COLOR_PRIMARY_BLUE, java.awt.Color.WHITE, KioskStyle.FONT_BODY_BOLD);
        KioskStyle.styleButton(btnSelesai, KioskStyle.COLOR_SUCCESS_GREEN, java.awt.Color.WHITE, KioskStyle.FONT_BODY_BOLD);

        txtEstimasi.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        txtCatatan.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));

        // Style JTables
        styleTable(tblTersedia, scrollPaneTersedia, new int[]{50, 160, 355, 150});
        styleTable(tblAktif, scrollPaneAktif, new int[]{50, 160, 100, 255, 150});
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

    public void setKontraktorInfo(String namaPerusahaan) {
        lblHeaderSub.setText("DASHBOARD MITRA KONTRAKTOR JALAN | " + namaPerusahaan.toUpperCase());
    }

    // Tab 1: Tersedia Methods
    public void setTersediaTabelData(ArrayList<Laporan> list) {
        this.tersediaList = list;
        DefaultTableModel model = (DefaultTableModel) tblTersedia.getModel();
        model.setRowCount(0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm");

        for (Laporan lap : list) {
            String formattedDate = (lap.getTanggal() != null) ? dateFormat.format(lap.getTanggal()) : "-";
            model.addRow(new Object[]{
                    lap.getId(),
                    lap.getJalan(),
                    lap.getDeskripsi(),
                    formattedDate
            });
        }
    }

    public Integer getSelectedTersediaId() {
        int selectedRow = tblTersedia.getSelectedRow();
        if (selectedRow == -1) return null;
        return (Integer) tblTersedia.getValueAt(selectedRow, 0);
    }

    public String getEstimasiHari() {
        return txtEstimasi.getText().trim();
    }

    public String getCatatanKontraktor() {
        return txtCatatan.getText().trim();
    }

    public void setKlaimErrorText(String text) {
        lblKlaimError.setText(text);
    }

    public void clearKlaimForm() {
        txtEstimasi.setText("");
        txtCatatan.setText("");
        lblKlaimError.setText(" ");
    }

    // Tab 2: Aktif Methods
    public void setAktifTabelData(ArrayList<Laporan> list) {
        this.aktifList = list;
        DefaultTableModel model = (DefaultTableModel) tblAktif.getModel();
        model.setRowCount(0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy, HH:mm");

        for (Laporan lap : list) {
            String formattedDate = (lap.getTanggal() != null) ? dateFormat.format(lap.getTanggal()) : "-";
            String estimasi = (lap.getEstimasiHari() != null) ? lap.getEstimasiHari() + " Hari" : "-";
            String catatan = (lap.getCatatanKontraktor() != null) ? lap.getCatatanKontraktor() : "-";
            
            model.addRow(new Object[]{
                    lap.getId(),
                    lap.getJalan(),
                    estimasi,
                    catatan,
                    formattedDate
            });
        }
    }

    public Integer getSelectedAktifId() {
        int selectedRow = tblAktif.getSelectedRow();
        if (selectedRow == -1) return null;
        return (Integer) tblAktif.getValueAt(selectedRow, 0);
    }

    // Action listeners
    public void addKlaimListener(ActionListener listener) {
        btnKlaim.addActionListener(listener);
    }

    public void addSelesaiListener(ActionListener listener) {
        btnSelesai.addActionListener(listener);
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
        panelTersedia = new javax.swing.JPanel();
        scrollPaneTersedia = new javax.swing.JScrollPane();
        tblTersedia = new javax.swing.JTable();
        lblKlaimTitle = new javax.swing.JLabel();
        lblEstimasi = new javax.swing.JLabel();
        txtEstimasi = new javax.swing.JTextField();
        lblCatatan = new javax.swing.JLabel();
        txtCatatan = new javax.swing.JTextField();
        btnKlaim = new javax.swing.JButton();
        lblKlaimError = new javax.swing.JLabel();
        panelAktif = new javax.swing.JPanel();
        scrollPaneAktif = new javax.swing.JScrollPane();
        tblAktif = new javax.swing.JTable();
        btnSelesai = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        lblFooter = new javax.swing.JLabel();
        lblKioskId = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("JalanSafe - Dashboard Kontraktor");
        setResizable(false);
        getContentPane().setLayout(null);

        headerPanel.setBackground(new java.awt.Color(13, 71, 161));
        headerPanel.setLayout(null);

        lblHeaderTitle.setFont(new java.awt.Font("Outfit", 1, 28)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblHeaderTitle.setText("JalanSafe");
        headerPanel.add(lblHeaderTitle);
        lblHeaderTitle.setBounds(20, 10, 200, 30);

        lblHeaderSub.setFont(new java.awt.Font("Inter", 1, 12)); // NOI18N
        lblHeaderSub.setForeground(new java.awt.Color(144, 202, 249));
        lblHeaderSub.setText("DASHBOARD MITRA KONTRAKTOR JALAN");
        headerPanel.add(lblHeaderSub);
        lblHeaderSub.setBounds(20, 40, 600, 20);

        getContentPane().add(headerPanel);
        headerPanel.setBounds(0, 0, 800, 70);

        tabbedPane.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N

        panelTersedia.setLayout(null);

        tblTersedia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Lokasi Jalan", "Keterangan Laporan", "Tanggal Lapor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneTersedia.setViewportView(tblTersedia);

        panelTersedia.add(scrollPaneTersedia);
        scrollPaneTersedia.setBounds(10, 10, 715, 170);

        lblKlaimTitle.setFont(new java.awt.Font("Outfit", 1, 14)); // NOI18N
        lblKlaimTitle.setForeground(new java.awt.Color(13, 71, 161));
        lblKlaimTitle.setText("Form Klaim & Rencana Kerja Mandiri:");
        panelTersedia.add(lblKlaimTitle);
        lblKlaimTitle.setBounds(10, 190, 300, 20);

        lblEstimasi.setFont(new java.awt.Font("Inter", 1, 12)); // NOI18N
        lblEstimasi.setText("Estimasi Waktu (Hari):");
        panelTersedia.add(lblEstimasi);
        lblEstimasi.setBounds(10, 215, 180, 20);

        txtEstimasi.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        panelTersedia.add(txtEstimasi);
        txtEstimasi.setBounds(10, 240, 180, 35);

        lblCatatan.setFont(new java.awt.Font("Inter", 1, 12)); // NOI18N
        lblCatatan.setText("Catatan Kontraktor / Rencana Kerja:");
        panelTersedia.add(lblCatatan);
        lblCatatan.setBounds(210, 215, 320, 20);

        txtCatatan.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        panelTersedia.add(txtCatatan);
        txtCatatan.setBounds(210, 240, 320, 35);

        btnKlaim.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N
        btnKlaim.setText("Klaim Pekerjaan");
        panelTersedia.add(btnKlaim);
        btnKlaim.setBounds(550, 235, 170, 45);

        lblKlaimError.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        lblKlaimError.setForeground(new java.awt.Color(211, 47, 47));
        lblKlaimError.setText(" ");
        panelTersedia.add(lblKlaimError);
        lblKlaimError.setBounds(10, 290, 710, 20);

        tabbedPane.addTab("Pekerjaan Tersedia", panelTersedia);

        panelAktif.setLayout(null);

        tblAktif.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Lokasi Jalan", "Estimasi (Hari)", "Catatan / Rencana Kerja", "Tanggal Klaim"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneAktif.setViewportView(tblAktif);

        panelAktif.add(scrollPaneAktif);
        scrollPaneAktif.setBounds(10, 10, 715, 250);

        btnSelesai.setFont(new java.awt.Font("Inter", 1, 14)); // NOI18N
        btnSelesai.setText("Tandai Selesai");
        panelAktif.add(btnSelesai);
        btnSelesai.setBounds(550, 275, 170, 45);

        tabbedPane.addTab("Proyek Aktif Saya", panelAktif);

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
        java.awt.EventQueue.invokeLater(() -> new KontraktorFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKlaim;
    private javax.swing.JButton btnSelesai;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblCatatan;
    private javax.swing.JLabel lblEstimasi;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblHeaderSub;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblKioskId;
    private javax.swing.JLabel lblKlaimError;
    private javax.swing.JLabel lblKlaimTitle;
    private javax.swing.JPanel panelAktif;
    private javax.swing.JPanel panelTersedia;
    private javax.swing.JScrollPane scrollPaneAktif;
    private javax.swing.JScrollPane scrollPaneTersedia;
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JTable tblAktif;
    private javax.swing.JTable tblTersedia;
    private javax.swing.JTextField txtCatatan;
    private javax.swing.JTextField txtEstimasi;
    // End of variables declaration//GEN-END:variables
}
