package com.railway.dao;
import com.railway.util.DatabaseConnection;
import com.railway.model.Reservation;
import com.railway.util.DatabaseConnection;
import com.railway.util.PNRGenerator;
import com.railway.util.UserSession;
import javax.swing.JOptionPane;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {
    public boolean addReservation(Reservation r) {
    try {
        Connection con =DatabaseConnection.getConnection();
        String pnr ="PNR" + System.currentTimeMillis()%1000000;
        r.setPnrNumber(pnr);
        String query =
"INSERT INTO reservations " +
"(username, pnr_number, passenger_name, age, " +
"train_number, journey_date, source_station, " +
"destination_station, class_type, seat_number) " +
"VALUES(?,?,?,?,?,?,?,?,?,?)";
       PreparedStatement pst =con.prepareStatement(query);
pst.setString(1, r.getUsername());
pst.setString(2, r.getPnrNumber());
pst.setString(3,r.getPassengerName());
pst.setInt(4,r.getAge());
pst.setString(5,r.getTrainNumber());
pst.setDate(6,r.getJourneyDate());
pst.setString(7,r.getSourceStation());
pst.setString(8,r.getDestinationStation());
pst.setString(9,r.getClassType());
pst.setString(10,r.getSeatNumber());
        return pst.executeUpdate() > 0;
    } catch (Exception e) {
    JOptionPane.showMessageDialog(
            null,
            e.getMessage());
    e.printStackTrace();
    return false;
}
}
    
    public boolean cancelReservation(String pnr) {
    try {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "DELETE FROM reservations WHERE pnr_number=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, pnr);
        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

public java.util.List<Reservation>getAllReservations() throws SQLException {
    java.util.List<Reservation> list =new java.util.ArrayList<>();
    String sql ="SELECT * FROM reservations " +"WHERE username = ?";
    Connection conn =DatabaseConnection.getConnection();
    PreparedStatement ps =conn.prepareStatement(sql);
    ps.setString(1,UserSession.username);
    ResultSet rs =ps.executeQuery();
    while(rs.next()) {
        Reservation r =new Reservation();
        r.setPnrNumber(rs.getString("pnr_number"));
        r.setPassengerName(rs.getString("passenger_name"));
        r.setAge(rs.getInt("age"));
        r.setTrainNumber(rs.getString("train_number"));
        r.setJourneyDate(rs.getDate("journey_date"));
        r.setSourceStation(rs.getString("source_station"));
        r.setDestinationStation(rs.getString("destination_station"));
        r.setClassType(rs.getString("class_type"));
        r.setSeatNumber(rs.getString("seat_number"));
        list.add(r);
    }
    return list;
}

    public ResultSet searchTrains(String source,String destination)throws Exception {
        Connection conn =DatabaseConnection.getConnection();
        String sql ="SELECT * FROM trains " +"WHERE source_station = ? " + "AND destination_station = ? " +
        "AND is_active = 1";
        PreparedStatement ps =conn.prepareStatement(sql);
        ps.setString(1, source);
        ps.setString(2, destination);
        return ps.executeQuery();
    }

    public Reservation findByPNR(String pnr)
            throws SQLException {
        String sql ="SELECT * FROM reservations WHERE pnr_number = ?";
        try (Connection conn =DatabaseConnection.getConnection();
             PreparedStatement ps =conn.prepareStatement(sql)) {
            ps.setString(1, pnr);
            try (ResultSet rs =ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public boolean deleteReservation(String pnr)
            throws SQLException {
        String sql ="DELETE FROM reservations WHERE pnr_number = ?";
        try (Connection conn =DatabaseConnection.getConnection();
             PreparedStatement ps =conn.prepareStatement(sql)) {
            ps.setString(1, pnr);
            return ps.executeUpdate() > 0;
        }
    }

    public String bookReservation(Reservation r)
            throws SQLException {
        String pnr =PNRGenerator.generate();
String query =
"INSERT INTO reservations " +
"(username, pnr_number, passenger_name, age, " +
"train_number, journey_date, source_station, " +
"destination_station, class_type, seat_number) " +
"VALUES(?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn =DatabaseConnection.getConnection();
             PreparedStatement ps =conn.prepareStatement(query)) {
            ps.setString(1, r.getPnrNumber());
            ps.setString(2,r.getPassengerName());
            ps.setInt(3,r.getAge());
            ps.setString(4,r.getTrainNumber());
            ps.setDate(5, r.getJourneyDate());
            ps.setString(6,r.getSourceStation());
            ps.setString(7,r.getDestinationStation());
            ps.setString(8,r.getClassType());
            ps.setString(9,r.getSeatNumber());
            if (ps.executeUpdate() > 0) {
                return pnr;
            }
        }
        return null;
    }

    private Reservation mapRow(ResultSet rs)
        throws SQLException {
    Reservation r =new Reservation();
    r.setPnrNumber(rs.getString("pnr_number"));
    r.setPassengerName(rs.getString("passenger_name"));
    r.setAge(rs.getInt("age"));
    r.setTrainNumber(rs.getString("train_number"));
    r.setJourneyDate(rs.getDate("journey_date"));
    r.setSourceStation(rs.getString("source_station"));
    r.setDestinationStation(rs.getString("destination_station"));
    r.setJourneyDate(rs.getDate("journey_date"));
    r.setClassType(rs.getString("class_type"));
    r.setSeatNumber(rs.getString("seat_number"));
    return r;
}
}