package com.bddcms.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.bddcms.dao.DonorDAO;
import com.bddcms.model.Donor;
import com.bddcms.util.ValidationUtil;

public class DonorPanel extends JPanel {
    private final JTextField id = new JTextField(), name = new JTextField(), phone = new JTextField(),
            email = new JTextField(), search = new JTextField();
    private final JComboBox<String> blood = new JComboBox<>(
            new String[] { "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-" });
    private final JComboBox<String> status = new JComboBox<>(new String[] { "Eligible", "Ineligible", "Pending" });
    private final DefaultTableModel model = new DefaultTableModel(
            new String[] { "ID", "Name", "Phone", "Email", "Blood", "Eligibility" }, 0);
    private final JTable table = new JTable(model);
    private final DonorDAO dao = new DonorDAO();

    public DonorPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        form.setBackground(UITheme.SURFACE);
        UITheme.styleField(id);
        UITheme.styleField(name);
        UITheme.styleField(phone);
        UITheme.styleField(email);
        UITheme.styleField(search);
        blood.setBackground(UITheme.SURFACE);
        blood.setForeground(UITheme.INK);
        status.setBackground(UITheme.SURFACE);
        status.setForeground(UITheme.INK);
        addField(form, "Donor ID", id);
        addField(form, "Name", name);
        addField(form, "Mobile", phone);
        addField(form, "Email", email);
        addField(form, "Blood Group", blood);
        addField(form, "Eligibility", status);
        JButton save = new JButton("Add / Save"), update = new JButton("Update"), delete = new JButton("Delete"),
                clear = new JButton("Clear");
        form.add(save);
        form.add(update);
        form.add(delete);
        form.add(clear);
        add(form, BorderLayout.NORTH);
        JPanel center = new JPanel(new BorderLayout(6, 6));
        center.setBackground(UITheme.PALE);
        JPanel searchBar = new JPanel(new BorderLayout(6, 6));
        searchBar.setBackground(UITheme.SURFACE);
        searchBar.add(new JLabel("Search name / blood group"), BorderLayout.WEST);
        searchBar.add(search);
        JButton find = new JButton("Search");
        searchBar.add(find, BorderLayout.EAST);
        center.add(searchBar, BorderLayout.NORTH);
        center.add(new JScrollPane(table));
        add(center);
        save.addActionListener(e -> save(false));
        update.addActionListener(e -> save(true));
        delete.addActionListener(e -> delete());
        clear.addActionListener(e -> clear());
        find.addActionListener(e -> load());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                id.setText("" + model.getValueAt(r, 0));
                name.setText("" + model.getValueAt(r, 1));
                phone.setText("" + model.getValueAt(r, 2));
                email.setText("" + model.getValueAt(r, 3));
                blood.setSelectedItem(model.getValueAt(r, 4));
                status.setSelectedItem(model.getValueAt(r, 5));
            }
        });
        load();
    }

    private void addField(JPanel p, String label, JComponent c) {
        p.add(new JLabel(label));
        p.add(c);
    }

    private void save(boolean updating) {
        String error = ValidationUtil.integer(id.getText(), "Donor ID");
        if (error == null)
            error = ValidationUtil.required(name.getText(), "Name");
        if (error == null)
            error = ValidationUtil.name(name.getText());
        if (error == null)
            error = ValidationUtil.phone(phone.getText());
        if (error == null)
            error = ValidationUtil.email(email.getText());
        if (error == null)
            error = ValidationUtil.bloodGroup((String) blood.getSelectedItem());
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Donor d = new Donor(Integer.parseInt(id.getText()), name.getText().trim(), phone.getText().trim(),
                    email.getText().trim(), (String) blood.getSelectedItem(), (String) status.getSelectedItem());
            if (updating)
                dao.update(d);
            else
                dao.save(d);
            JOptionPane.showMessageDialog(this, updating ? "Donor updated." : "Donor saved.");
            clear();
            load();
        } catch (SQLException ex) {
            showDatabaseError(ex);
        }
    }

    private void delete() {
        if (id.getText().isBlank())
            return;
        try {
            dao.delete(Integer.parseInt(id.getText()));
            JOptionPane.showMessageDialog(this, "Donor deleted.");
            clear();
            load();
        } catch (Exception ex) {
            showDatabaseError(ex);
        }
    }

    private void load() {
        try {
            model.setRowCount(0);
            for (Donor d : dao.findAll(search.getText()))
                model.addRow(new Object[] { d.donorId(), d.donorName(), d.phone(), d.email(), d.bloodGroup(),
                        d.eligibilityStatus() });
        } catch (SQLException ex) {
            showDatabaseError(ex);
        }
    }

    private void clear() {
        id.setText("");
        name.setText("");
        phone.setText("");
        email.setText("");
        blood.setSelectedIndex(0);
        status.setSelectedIndex(0);
        table.clearSelection();
    }

    private void showDatabaseError(Exception ex) {
        System.err.println(ex.getMessage());
        JOptionPane.showMessageDialog(this,
                "Unable to complete database operation. Check MySQL connection and constraints.", "Database error",
                JOptionPane.ERROR_MESSAGE);
    }
}
