package com.bddcms.ui;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class LogoutFrame extends JFrame {

    public LogoutFrame() {
        UITheme.install();
        setTitle("BDDCMS | Logged Out");
        setSize(520, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new BloodBackdrop(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(32, 48, 32, 48));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 8, 10, 8);
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("You have been logged out", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(UITheme.INK);
        panel.add(title, constraints);

        constraints.gridy++;
        JLabel message = new JLabel("Thank you for using BDDCMS.", SwingConstants.CENTER);
        message.setForeground(UITheme.MUTED);
        panel.add(message, constraints);

        constraints.gridy++;
        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        JButton login = new JButton("Back to Login");
        JButton exit = new JButton("Exit");
        UITheme.styleButton(login, UITheme.TEAL);
        UITheme.styleSecondaryButton(exit);
        buttons.add(login);
        buttons.add(exit);
        panel.add(buttons, constraints);

        login.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        exit.addActionListener(e -> System.exit(0));
        add(panel);
    }
}
