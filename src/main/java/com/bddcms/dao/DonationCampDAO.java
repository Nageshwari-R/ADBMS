package com.bddcms.dao;
import com.bddcms.model.DonationCamp; import com.bddcms.util.DBConnection; import java.sql.*; import java.util.ArrayList; import java.util.List;
public class DonationCampDAO {
 public List<DonationCamp> findAll() throws SQLException {List<DonationCamp> x=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM DONATION_CAMP ORDER BY camp_date")){try(ResultSet r=p.executeQuery()){while(r.next())x.add(new DonationCamp(r.getInt(1),r.getString(2),r.getDate(3).toLocalDate(),r.getString(4),r.getString(5)));}}return x;}
 public void save(DonationCamp d)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO DONATION_CAMP VALUES(?,?,?,?,?)")){p.setInt(1,d.campId());p.setString(2,d.campName());p.setDate(3,Date.valueOf(d.campDate()));p.setString(4,d.location());p.setString(5,d.organizer());p.executeUpdate();}}
 public void update(DonationCamp d)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE DONATION_CAMP SET camp_name=?,camp_date=?,location=?,organizer=? WHERE camp_id=?")){p.setString(1,d.campName());p.setDate(2,Date.valueOf(d.campDate()));p.setString(3,d.location());p.setString(4,d.organizer());p.setInt(5,d.campId());p.executeUpdate();}}
 public void delete(int id)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM DONATION_CAMP WHERE camp_id=?")){p.setInt(1,id);p.executeUpdate();}}
}
