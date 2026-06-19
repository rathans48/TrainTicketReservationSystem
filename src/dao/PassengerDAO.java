/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Passenger;
import util.DBConnection;
/**
 *
 * @author Rathan S
 */
public class PassengerDAO {
    /**
     * Adds a new passenger associated with a booking.
     * This should be called *after* a booking is created.
     * Returns true if successful, false otherwise.
     */
    public boolean addPassenger(Passenger passenger) {
        String sql = "INSERT INTO passengers (booking_id, name, age, gender) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, passenger.getBookingId());
            pstmt.setString(2, passenger.getName());
            pstmt.setInt(3, passenger.getAge());
            pstmt.setString(4, passenger.getGender());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding passenger: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Gets all passengers for a specific booking.
     * Returns a List of Passenger objects.
     */
    public List<Passenger> getPassengersByBookingId(long bookingId) {
        String sql = "SELECT * FROM passengers WHERE booking_id = ?";
        List<Passenger> passengers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, bookingId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Passenger passenger = new Passenger(
                        rs.getLong("id"),
                        rs.getLong("booking_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender")
                    );
                    passengers.add(passenger);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting passengers by booking ID: " + e.getMessage());
            e.printStackTrace();
        }
        return passengers;
    }
}
