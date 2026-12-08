package com.bddcms.ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;

final class UITheme {
    static final Color INK = Color.BLACK;
    static final Color MUTED = Color.BLACK;
    static final Color NAVY = Color.BLACK;
    static final Color TEAL = new Color(28, 142, 133);
    static final Color PALE = new Color(255, 235, 235);
    static final Color LINE = new Color(235, 205, 205);
    static final Color WHITE = Color.WHITE;
    static final Color SURFACE = Color.WHITE;
    static final Color RED = Color.RED;
    static final Color BLOOD_RED = new Color(150, 24, 42);
    static final Color BLOOD_RED_DARK = new Color(92, 12, 28);

    private UITheme() { }

    static void install() {
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 13));
        UIManager.put("Label.foreground", INK);
        UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 13));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 13));
        UIManager.put("TabbedPane.font", new Font("Segoe UI", Font.BOLD, 13));
        UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 12));
        UIManager.put("TableHeader.font", new Font("Segoe UI", Font.BOLD, 12));
    }

    static void styleButton(JButton button, Color background) {
        button.setBackground(background);
        button.setForeground(WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    static void styleSecondaryButton(JButton button) {
        button.setBackground(SURFACE);
        button.setForeground(INK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(new LineBorder(LINE), BorderFactory.createEmptyBorder(8, 14, 8, 14)));
    }

    static void styleField(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(new LineBorder(LINE), BorderFactory.createEmptyBorder(7, 9, 7, 9)));
        field.setBackground(SURFACE);
        field.setForeground(INK);
    }

    static void styleTable(JTable table) {
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new java.awt.Dimension(0, 1));
        table.setSelectionBackground(new Color(126, 24, 42));
        table.setSelectionForeground(INK);
        table.getTableHeader().setBackground(PALE);
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setBorder(BorderFactory.createEmptyBorder());
        table.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 34));
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focused, int row, int column) {
                Component cell = super.getTableCellRendererComponent(table, value, selected, focused, row, column);
                cell.setBackground(selected ? new Color(126, 24, 42) : row % 2 == 0 ? SURFACE : PALE);
                cell.setForeground(INK);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return cell;
            }
        });
    }
}