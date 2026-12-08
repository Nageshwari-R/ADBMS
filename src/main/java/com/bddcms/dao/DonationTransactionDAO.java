package com.bddcms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.bddcms.model.DonationTransaction;
import com.bddcms.util.DBConnection;

public class DonationTransactionDAO {

    public List<String[]> findAll() throws SQLException {
        List<String[]> x = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("SELECT * FROM DONATION_TRANSACTION ORDER BY transaction_date DESC"); ResultSet r = p.executeQuery()) {
            while (r.next()) {
                x.add(new String[]{"" + r.getInt(1), "" + r.getInt(2), r.getDate(3).toString(), r.getString(4), "" + r.getDouble(5), Objects.toString(r.getString(6), "")});
        
            }}
        return x;
    }

    public void save(DonationTransaction t) throws SQLException {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO DONATION_TRANSACTION VALUES(?,?,?,?,?,?)")) {
            p.setInt(1, t.transactionId());
            p.setInt(2, t.allocationId());
            p.setDate(3, Date.valueOf(t.transactionDate()));
            p.setString(4, t.transactionType());
            p.setDouble(5, t.units());
            p.setString(6, t.remarks());
            p.executeUpdate();
        }
    }
}
