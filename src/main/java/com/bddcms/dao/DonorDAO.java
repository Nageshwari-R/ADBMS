package com.bddcms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.bddcms.model.Donor;
import com.bddcms.util.DBConnection;

public class DonorDAO {
  private static final String BASE = "SELECT donor_id,donor_name,phone,email,blood_group,eligibility_status FROM DONOR";

  public List<Donor> findAll(String filter) throws SQLException {
    List<Donor> list = new ArrayList<>();
    String sql = BASE + " WHERE donor_name LIKE ? OR blood_group LIKE ? ORDER BY donor_id";
    try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
      String f = "%" + (filter == null ? "" : filter) + "%";
      p.setString(1, f);
      p.setString(2, f);
      try (ResultSet r = p.executeQuery()) {
        while (r.next())
          list.add(map(r));
      }
    }
    return list;
  }

  public void save(Donor d) throws SQLException {
    String q = "INSERT INTO DONOR VALUES(?,?,?,?,?,?)";
    try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q)) {
      p.setInt(1, d.donorId());
      p.setString(2, d.donorName());
      p.setString(3, d.phone());
      p.setString(4, d.email().isBlank() ? null : d.email());
      p.setString(5, d.bloodGroup());
      p.setString(6, d.eligibilityStatus());
      p.executeUpdate();
    }
  }

  public void update(Donor d) throws SQLException {
    String q = "UPDATE DONOR SET donor_name=?,phone=?,email=?,blood_group=?,eligibility_status=? WHERE donor_id=?";
    try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q)) {
      p.setString(1, d.donorName());
      p.setString(2, d.phone());
      p.setString(3, d.email().isBlank() ? null : d.email());
      p.setString(4, d.bloodGroup());
      p.setString(5, d.eligibilityStatus());
      p.setInt(6, d.donorId());
      p.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection c = DBConnection.getConnection();
        PreparedStatement p = c.prepareStatement("DELETE FROM DONOR WHERE donor_id=?")) {
      p.setInt(1, id);
      p.executeUpdate();
    }
  }

  private Donor map(ResultSet r) throws SQLException {
    return new Donor(r.getInt(1), r.getString(2), r.getString(3), Objects.toString(r.getString(4), ""), r.getString(5),
        r.getString(6));
  }
}
