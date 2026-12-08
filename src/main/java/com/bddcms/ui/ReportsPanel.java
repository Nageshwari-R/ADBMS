package com.bddcms.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.bddcms.util.DBConnection;

public class ReportsPanel extends JPanel {

    private final DefaultTableModel model = new DefaultTableModel();
    private final CampChart chart = new CampChart();

    public ReportsPanel() {
        UITheme.install();
        setLayout(new BorderLayout(8, 8));
        setBackground(UITheme.PALE);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 20, 20, 20));
        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        String[][] reports = {{"Donors by blood group", "SELECT blood_group,COUNT(*) AS donors FROM DONOR GROUP BY blood_group"}, {"Blood collected by group", "SELECT dr.blood_group,SUM(d.units_donated) AS units FROM DONOR dr JOIN DONATION d ON d.donor_id=dr.donor_id GROUP BY dr.blood_group"}, {"Donations by camp", "SELECT c.camp_name,COUNT(d.donation_id) donations,SUM(d.units_donated) units FROM DONATION_CAMP c LEFT JOIN DONATION d ON d.camp_id=c.camp_id GROUP BY c.camp_id,c.camp_name"}, {"Allocation details", "SELECT * FROM Donation_Allocation_Summary"}};
        for (String[] r : reports) {
            JButton b = new JButton(r[0]);
            UITheme.styleSecondaryButton(b);
            buttons.add(b);
            b.addActionListener(e -> run(r[1]));
        }
        JButton campChart = new JButton("Camps by month/year");
        UITheme.styleSecondaryButton(campChart);
        buttons.add(campChart);
        campChart.addActionListener(e -> loadCampChart());
        JPanel heading = new JPanel(new BorderLayout(0, 8));
        heading.setOpaque(false);
        javax.swing.JLabel title = new javax.swing.JLabel("Reports and insights");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(UITheme.INK);
        heading.add(title, BorderLayout.NORTH);
        heading.add(buttons, BorderLayout.SOUTH);
        add(heading, BorderLayout.NORTH);
        JTable table = new JTable(model);
        UITheme.styleTable(table);
        javax.swing.JSplitPane split = new javax.swing.JSplitPane(javax.swing.JSplitPane.VERTICAL_SPLIT, chart, new JScrollPane(table));
        split.setResizeWeight(.52);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);
        loadCampChart();
    }

    private void loadCampChart() {
        String q = "SELECT YEAR(camp_date) AS camp_year, MONTH(camp_date) AS camp_month, COUNT(*) AS camps "
                + "FROM DONATION_CAMP GROUP BY YEAR(camp_date), MONTH(camp_date) "
                + "ORDER BY camp_year, camp_month";
        List<CampPoint> points = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q); ResultSet r = p.executeQuery()) {
            while (r.next()) {
                points.add(new CampPoint(YearMonth.of(r.getInt("camp_year"), r.getInt("camp_month")), r.getInt("camps")));
            }
            chart.setPoints(points);
            run(q);
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            JOptionPane.showMessageDialog(this, "Unable to load camp chart. Check MySQL connection.", "Report error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void run(String q) {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q); ResultSet r = p.executeQuery()) {
            ResultSetMetaData m = r.getMetaData();
            model.setColumnCount(0);
            model.setRowCount(0);
            for (int i = 1; i <= m.getColumnCount(); i++) {
                model.addColumn(m.getColumnLabel(i));
            
            }while (r.next()) {
                Object[] row = new Object[m.getColumnCount()];
                for (int i = 0; i < row.length; i++) {
                    row[i] = r.getObject(i + 1);
                
                }model.addRow(row);
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            JOptionPane.showMessageDialog(this, "Unable to load report. Check MySQL connection.", "Report error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private record CampPoint(YearMonth month, int camps) { }

    private static final class CampChart extends JPanel {
        private List<CampPoint> points = List.of();

        CampChart() {
            setBackground(UITheme.SURFACE);
            setPreferredSize(new Dimension(500, 260));
            setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 14, 8, 14));
        }

        void setPoints(List<CampPoint> points) {
            this.points = points;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(UITheme.INK);
            g.setFont(new Font("Segoe UI", Font.BOLD, 15));
            g.drawString("Donation camps by month and year", 18, 24);
            if (points.isEmpty()) {
                g.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                g.setColor(UITheme.MUTED);
                g.drawString("No camp data available.", 18, 54);
                g.dispose();
                return;
            }
            int left = 48;
            int top = 46;
            int bottom = getHeight() - 42;
            int chartHeight = Math.max(1, bottom - top);
            int max = points.stream().mapToInt(CampPoint::camps).max().orElse(1);
            int slot = Math.max(42, (getWidth() - left - 24) / points.size());
            int barWidth = Math.max(18, slot - 16);
            g.setColor(UITheme.LINE);
            g.drawLine(left, top, left, bottom);
            g.drawLine(left, bottom, getWidth() - 14, bottom);
            for (int i = 0; i < points.size(); i++) {
                CampPoint point = points.get(i);
                int barHeight = Math.max(2, chartHeight * point.camps() / max);
                int x = left + i * slot + 8;
                int y = bottom - barHeight;
                g.setColor(UITheme.TEAL);
                g.fillRect(x, y, barWidth, barHeight);
                g.setColor(UITheme.NAVY);
                g.setFont(new Font("Segoe UI", Font.BOLD, 11));
                g.drawString(String.valueOf(point.camps()), x + barWidth / 2 - 3, y - 5);
                g.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                String label = point.month().getMonth().toString().substring(0, 3) + " " + point.month().getYear();
                g.drawString(label, x - 2, bottom + 18);
            }
            g.dispose();
        }
    }
}
