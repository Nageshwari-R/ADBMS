package com.bddcms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bddcms.model.Donation;
import com.bddcms.util.DBConnection;

public class DonationDAO {

    public List<String[]> findAll() throws SQLException {
        List<String[]> x = new ArrayList<>();
        String q = "SELECT d.donation_id,dr.donor_name,c.camp_name,d.donation_date,d.units_donated,d.screening_status FROM DONATION d JOIN DONOR dr ON dr.donor_id=d.donor_id JOIN DONATION_CAMP c ON c.camp_id=d.camp_id ORDER BY d.donation_date DESC";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q); ResultSet r = p.executeQuery()) {
            while (r.next()) {
                x.add(new String[]{"" + r.getInt(1), r.getString(2), r.getString(3), r.getDate(4).toString(), "" + r.getDouble(5), r.getString(6)});
        
            }}
        return x;
    }

    public void save(Donation d) throws SQLException {
        String q = "INSERT INTO DONATION VALUES(?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, d.donationId());
            p.setInt(2, d.donorId());
            p.setInt(3, d.campId());
            p.setDate(4, Date.valueOf(d.donationDate()));
            p.setDouble(5, d.unitsDonated());
            p.setString(6, d.screeningStatus());
            p.executeUpdate();
        }
    }
}
