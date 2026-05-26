package com.railway.dao;

import com.railway.model.Train;
import com.railway.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainDAO {
    public Train findByNumber(String trainNumber) throws SQLException {
        String sql = "SELECT * FROM trains WHERE train_number = ? AND is_active = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trainNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }
    public List<Train> getAllActiveTrains() throws SQLException {
        List<Train> list = new ArrayList<>();
        String sql = "SELECT * FROM trains WHERE is_active = 1 ORDER BY train_number";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }
    public List<Train> searchTrains(String source, String destination) throws SQLException {
        List<Train> list = new ArrayList<>();
        String sql = "SELECT * FROM trains WHERE source_station LIKE ? AND destination_station LIKE ? AND is_active = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + source + "%");
            ps.setString(2, "%" + destination + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }
    public int bookedSeats(String trainNumber, String classType, java.sql.Date date) throws SQLException {
        String sql = """
            SELECT COUNT(*) FROM reservations
            WHERE train_number = ? AND class_type = ? AND journey_date = ?
              AND booking_status IN ('CONFIRMED','WAITING')
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trainNumber);
            ps.setString(2, classType);
            ps.setDate(3, date);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }
    public int availableSeats(String trainNumber, String classType, java.sql.Date date) throws SQLException {
        Train train = findByNumber(trainNumber);
        if (train == null) return -1;
        int total  = train.capacityForClass(classType);
        int booked = bookedSeats(trainNumber, classType, date);
        return total - booked;
    }
    public boolean addTrain(Train t) throws SQLException {
        String sql = """
            INSERT INTO trains
              (train_number, train_name, source_station, destination_station,
               departure_time, arrival_time,
               total_seats_sleeper, total_seats_ac3, total_seats_ac2, total_seats_ac1,
               fare_sleeper, fare_ac3, fare_ac2, fare_ac1)
            VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getTrainNumber());
            ps.setString(2, t.getTrainName());
            ps.setString(3, t.getSourceStation());
            ps.setString(4, t.getDestinationStation());
            ps.setString(5, t.getDepartureTime());
            ps.setString(6, t.getArrivalTime());
            ps.setInt(7,    t.getTotalSleeper());
            ps.setInt(8,    t.getTotalAC3());
            ps.setInt(9,    t.getTotalAC2());
            ps.setInt(10,   t.getTotalAC1());
            ps.setBigDecimal(11, t.getFareSleeper());
            ps.setBigDecimal(12, t.getFareAC3());
            ps.setBigDecimal(13, t.getFareAC2());
            ps.setBigDecimal(14, t.getFareAC1());
            return ps.executeUpdate() > 0;
        }
    }
    public boolean updateTrain(Train t) throws SQLException {
        String sql = """
            UPDATE trains SET train_name=?, source_station=?, destination_station=?,
              departure_time=?, arrival_time=?,
              total_seats_sleeper=?, total_seats_ac3=?, total_seats_ac2=?, total_seats_ac1=?,
              fare_sleeper=?, fare_ac3=?, fare_ac2=?, fare_ac1=?
            WHERE train_number=?
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,  t.getTrainName());
            ps.setString(2,  t.getSourceStation());
            ps.setString(3,  t.getDestinationStation());
            ps.setString(4,  t.getDepartureTime());
            ps.setString(5,  t.getArrivalTime());
            ps.setInt(6,     t.getTotalSleeper());
            ps.setInt(7,     t.getTotalAC3());
            ps.setInt(8,     t.getTotalAC2());
            ps.setInt(9,     t.getTotalAC1());
            ps.setBigDecimal(10, t.getFareSleeper());
            ps.setBigDecimal(11, t.getFareAC3());
            ps.setBigDecimal(12, t.getFareAC2());
            ps.setBigDecimal(13, t.getFareAC1());
            ps.setString(14, t.getTrainNumber());
            return ps.executeUpdate() > 0;
        }
    }
    public boolean deleteTrain(String trainNumber) throws SQLException {
        String sql = "UPDATE trains SET is_active = 0 WHERE train_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trainNumber);
            return ps.executeUpdate() > 0;
        }
    }
    private Train mapRow(ResultSet rs) throws SQLException {
        Train t = new Train();
        t.setTrainId(rs.getInt("train_id"));
        t.setTrainNumber(rs.getString("train_number"));
        t.setTrainName(rs.getString("train_name"));
        t.setSourceStation(rs.getString("source_station"));
        t.setDestinationStation(rs.getString("destination_station"));
        t.setDepartureTime(rs.getString("departure_time"));
        t.setArrivalTime(rs.getString("arrival_time"));
        t.setTotalSleeper(rs.getInt("total_seats_sleeper"));
        t.setTotalAC3(rs.getInt("total_seats_ac3"));
        t.setTotalAC2(rs.getInt("total_seats_ac2"));
        t.setTotalAC1(rs.getInt("total_seats_ac1"));
        t.setFareSleeper(rs.getBigDecimal("fare_sleeper"));
        t.setFareAC3(rs.getBigDecimal("fare_ac3"));
        t.setFareAC2(rs.getBigDecimal("fare_ac2"));
        t.setFareAC1(rs.getBigDecimal("fare_ac1"));
        t.setActive(rs.getInt("is_active") == 1);
        return t;
    }
}