package com.bddcms.ui;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {

    private final JTextField username = new JTextField();
    private final JPasswordField password = new JPasswordField();

    public LoginFrame() {
        UITheme.install();
        setTitle("BDDCMS | Login");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        JPanel p = new BloodBackdrop(new GridBagLayout());
        p.setBorder(BorderFactory.createEmptyBorder(28, 55, 28, 55));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(7, 7, 7, 7);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        JLabel title = new JLabel("BLOOD DONOR AND DONATION CAMP MANAGEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(UITheme.INK);
        p.add(title, g);
        g.gridwidth = 1;
        g.gridy++;
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(UITheme.MUTED);
        p.add(usernameLabel, g);
        g.gridx = 1;
        UITheme.styleField(username);
        p.add(username, g);
        g.gridx = 0;
        g.gridy++;
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(UITheme.MUTED);
        p.add(passwordLabel, g);
        g.gridx = 1;
        UITheme.styleField(password);
        p.add(password, g);
        JButton login = new JButton("Login");
        JButton exit = new JButton("Exit");
        UITheme.styleButton(login, UITheme.TEAL);
        UITheme.styleSecondaryButton(exit);
        g.gridx = 0;
        g.gridy++;
        p.add(login, g);
        g.gridx = 1;
        p.add(exit, g);
        add(p);
        login.addActionListener(e -> login());
        exit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(login);
    }

    private void login() {
        if (username.getText().trim().equals("admin") && new String(password.getPassword()).equals("admin")) {
            JOptionPane.showMessageDialog(this, "Login successful!", "Welcome", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new DashboardFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login failed", JOptionPane.ERROR_MESSAGE);
    
        }}
}
