package com.jalansafe.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class KioskStyle {
    // Kiosk Palette (Premium Blue Theme)
    public static final Color COLOR_PRIMARY_BLUE = new Color(13, 71, 161);   // Deep Indigo
    public static final Color COLOR_ACCENT_BLUE = new Color(25, 118, 210);    // Royal Blue
    public static final Color COLOR_LIGHT_BLUE = new Color(144, 202, 249);   // Sky Blue
    public static final Color COLOR_ACCENT_RED = new Color(211, 47, 47);     // Vivid Red (used strictly for cancel/error/clear)
    public static final Color COLOR_WARNING_YELLOW = new Color(255, 179, 0); // Amber Yellow (used strictly for status warning)
    public static final Color COLOR_SUCCESS_GREEN = new Color(46, 125, 50);  // Forest Green (used strictly for status success)
    public static final Color COLOR_BACKGROUND = new Color(240, 244, 250);    // Light Ice Blue
    public static final Color COLOR_CARD_BG = Color.WHITE;
    public static final Color COLOR_TEXT_DARK = new Color(33, 33, 33);
    public static final Color COLOR_TEXT_MUTED = new Color(117, 117, 117);

    // Fonts
    public static final Font FONT_HEADER_LARGE = new Font("Outfit", Font.BOLD, 36);
    public static final Font FONT_HEADER_MEDIUM = new Font("Outfit", Font.BOLD, 22);
    public static final Font FONT_BODY_LARGE = new Font("Inter", Font.BOLD, 18);
    public static final Font FONT_BODY_NORMAL = new Font("Inter", Font.PLAIN, 15);
    public static final Font FONT_BODY_BOLD = new Font("Inter", Font.BOLD, 15);
    public static final Font FONT_KEYPAD = new Font("Inter", Font.BOLD, 24);

    public static void applyKioskTheme(JFrame frame, String title) {
        frame.setTitle(title);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(COLOR_BACKGROUND);
    }

    public static JPanel createHeaderPanel(String subtitle) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_PRIMARY_BLUE);
        headerPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        // Left section: Title & Subtitle
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 2, 2));
        titlePanel.setOpaque(false);

        JLabel lblTitle = new JLabel("JalanSafe");
        lblTitle.setFont(new Font("Outfit", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(subtitle.toUpperCase());
        lblSub.setFont(new Font("Inter", Font.BOLD, 12));
        lblSub.setForeground(COLOR_LIGHT_BLUE);

        titlePanel.add(lblTitle);
        titlePanel.add(lblSub);

        // Right section: Kiosk Brand Bar
        JPanel brandBar = new JPanel();
        brandBar.setOpaque(false);
        brandBar.setLayout(new BoxLayout(brandBar, BoxLayout.X_AXIS));
        
        JLabel brandBlue1 = new JLabel(" ■ ");
        brandBlue1.setForeground(COLOR_PRIMARY_BLUE);
        brandBlue1.setFont(new Font("Monospaced", Font.BOLD, 24));
        
        JLabel brandBlue2 = new JLabel(" ■ ");
        brandBlue2.setForeground(COLOR_ACCENT_BLUE);
        brandBlue2.setFont(new Font("Monospaced", Font.BOLD, 24));

        JLabel brandBlue3 = new JLabel(" ■ ");
        brandBlue3.setForeground(COLOR_LIGHT_BLUE);
        brandBlue3.setFont(new Font("Monospaced", Font.BOLD, 24));

        brandBar.add(brandBlue1);
        brandBar.add(brandBlue2);
        brandBar.add(brandBlue3);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(brandBar, BorderLayout.EAST);

        return headerPanel;
    }

    public static JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(Color.WHITE);
        footerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblCopy = new JLabel("© 2026 JalanSafe Kiosk. Layanan Mandiri Warga.");
        lblCopy.setFont(new Font("Inter", Font.PLAIN, 12));
        lblCopy.setForeground(COLOR_TEXT_MUTED);

        JLabel lblKioskId = new JLabel("KIOSK-ID: JLS-01");
        lblKioskId.setFont(new Font("Inter", Font.BOLD, 12));
        lblKioskId.setForeground(COLOR_PRIMARY_BLUE);

        footerPanel.add(lblCopy, BorderLayout.WEST);
        footerPanel.add(lblKioskId, BorderLayout.EAST);

        return footerPanel;
    }

    public static void styleButton(JButton button, Color bgColor, Color fgColor, Font font) {
        button.setFont(font);
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor.darker(), 1, true),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));

        // Hover Effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
    }

    public static void styleMenuButton(JButton button, String title, String subtitle, Color mainColor) {
        button.setLayout(new BorderLayout(5, 5));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230), 2, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblTitle = new JLabel(title, JLabel.CENTER);
        lblTitle.setFont(FONT_HEADER_MEDIUM);
        lblTitle.setForeground(COLOR_PRIMARY_BLUE);

        JLabel lblSub = new JLabel(subtitle, JLabel.CENTER);
        lblSub.setFont(FONT_BODY_NORMAL);
        lblSub.setForeground(COLOR_TEXT_MUTED);

        JPanel contentPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        contentPanel.setOpaque(false);
        contentPanel.add(lblTitle);
        contentPanel.add(lblSub);

        // Highlight bar on top
        JPanel barPanel = new JPanel();
        barPanel.setBackground(mainColor);
        barPanel.setPreferredSize(new Dimension(10, 8));

        button.add(barPanel, BorderLayout.NORTH);
        button.add(contentPanel, BorderLayout.CENTER);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(240, 245, 255));
                lblTitle.setForeground(COLOR_ACCENT_RED);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.WHITE);
                lblTitle.setForeground(COLOR_PRIMARY_BLUE);
            }
        });
    }
}
