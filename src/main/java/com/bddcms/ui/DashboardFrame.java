package com.bddcms.ui;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Font;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        UITheme.install();
        setTitle("BDDCMS | Dashboard");
        setSize(1180, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        BloodBackdrop backdrop = new BloodBackdrop(new BorderLayout());
        setContentPane(backdrop);

        JPanel banner = new JPanel(new BorderLayout(12, 0));
        banner.setBackground(UITheme.NAVY);
        banner.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        JLabel brand = new JLabel("BDDCMS  /  OPERATIONS DESK");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 19));
        brand.setForeground(UITheme.WHITE);
        JLabel subtitle = new JLabel("Blood inventory, donors and community care");
        subtitle.setForeground(new java.awt.Color(190, 218, 216));
        JPanel copy = new JPanel(new BorderLayout(0, 3));
        copy.setOpaque(false);
        copy.add(brand, BorderLayout.NORTH);
        copy.add(subtitle, BorderLayout.SOUTH);
        banner.add(copy, BorderLayout.WEST);
        JButton logoutButton = new JButton("Logout");
        UITheme.styleButton(logoutButton, UITheme.BLOOD_RED);
        banner.add(logoutButton, BorderLayout.EAST);
        add(banner, BorderLayout.NORTH);

        BloodBackdrop symbolRail = new BloodBackdrop(new BorderLayout());
        symbolRail.setPreferredSize(new java.awt.Dimension(150, 0));
        JLabel railLabel = new JLabel("BLOOD\nCARE", JLabel.CENTER);
        railLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        railLabel.setForeground(UITheme.INK);
        symbolRail.add(railLabel, BorderLayout.SOUTH);
        backdrop.add(symbolRail, BorderLayout.WEST);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setOpaque(false);
        tabs.setBackground(UITheme.PALE);
        tabs.setForeground(UITheme.INK);
        tabs.setBorder(BorderFactory.createEmptyBorder(14, 18, 18, 18));
        tabs.addTab("Donors", new DonorPanel());
        tabs.addTab("Camps", new DonationCampPanel());
        tabs.addTab("Donations", new DonationPanel());
        tabs.addTab("Allocations", new AllocationPanel());
        tabs.addTab("Transactions", new DonationTransactionPanel());
        tabs.addTab("Reports", new ReportsPanel());
        add(tabs, BorderLayout.CENTER);
        JMenuBar bar = new JMenuBar();
        JMenu app = new JMenu("Application");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem exit = new JMenuItem("Exit");
        app.add(logout);
        app.add(exit);
        bar.add(app);
        setJMenuBar(bar);
        logout.addActionListener(e -> logout());
        logoutButton.addActionListener(e -> logout());
        exit.addActionListener(e -> System.exit(0));
    }

    private void logout() {
        dispose();
        new LogoutFrame().setVisible(true);
    }
}
