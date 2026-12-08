package com.bddcms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.bddcms.model.Allocation;
import com.bddcms.util.DBConnection;

public class AllocationDAO {

    public List<String[]> findAll() throws SQLException {
        List<String[]> x = new ArrayList<>();
        String q = "SELECT allocation_id,donation_id,allocation_date,units_allocated,allocation_status,recipient_name FROM ALLOCATION ORDER BY allocation_date DESC";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q); ResultSet r = p.executeQuery()) {
            while (r.next()) {
                x.add(new String[]{"" + r.getInt(1), "" + r.getInt(2), r.getDate(3).toString(), "" + r.getDouble(4), r.getString(5), Objects.toString(r.getString(6), "")});
        
            }}
        return x;
    }

    public void save(Allocation a) throws SQLException {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO ALLOCATION VALUES(?,?,?,?,?,?)")) {
            p.setInt(1, a.allocationId());
            p.setInt(2, a.donationId());
            p.setDate(3, Date.valueOf(a.allocationDate()));
            p.setDouble(4, a.unitsAllocated());
            p.setString(5, a.allocationStatus());
            p.setString(6, a.recipientName());
            p.executeUpdate();
        }
    }

    public void allocateAndRecord(Allocation a, int transactionId, String transactionType, String remarks) throws SQLException {
        String lock = "SELECT d.units_donated-COALESCE((SELECT SUM(units_allocated) FROM ALLOCATION WHERE donation_id=d.donation_id AND allocation_status <> 'Cancelled'),0) FROM DONATION d WHERE d.donation_id=? FOR UPDATE";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement check = c.prepareStatement(lock); PreparedStatement insertA = c.prepareStatement("INSERT INTO ALLOCATION VALUES(?,?,?,?,?,?)"); PreparedStatement insertT = c.prepareStatement("INSERT INTO DONATION_TRANSACTION VALUES(?,?,?,?,?,?)")) {
                check.setInt(1, a.donationId());
                try (ResultSet r = check.executeQuery()) {
                    if (!r.next() || r.getDouble(1) < a.unitsAllocated()) {
                        throw new SQLException("Insufficient available donation quantity");
                
                    }}
                insertA.setInt(1, a.allocationId());
                insertA.setInt(2, a.donationId());
                insertA.setDate(3, Date.valueOf(a.allocationDate()));
                insertA.setDouble(4, a.unitsAllocated());
                insertA.setString(5, a.allocationStatus());
                insertA.setString(6, a.recipientName());
                insertA.executeUpdate();
                Savepoint point = c.setSavepoint("before_transaction");
                insertT.setInt(1, transactionId);
                insertT.setInt(2, a.allocationId());
                insertT.setDate(3, Date.valueOf(a.allocationDate()));
                insertT.setString(4, transactionType);
                insertT.setDouble(5, a.unitsAllocated());
                insertT.setString(6, remarks);
                insertT.executeUpdate();
                c.commit();
            } catch (SQLException ex) {
                c.rollback();
                throw ex;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}
