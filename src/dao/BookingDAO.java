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
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Booking;
import util.DBConnection;
/**
 *
 * @author Rathan S
 */
public class BookingDAO {
    /**
     * Creates a new booking in the database.
     * This method should be called as part of a transaction in the Service layer.
     * Returns the created Booking object with its new ID.
     */
    public Booking createBooking(Booking booking) {
        // Note: created_at has a DEFAULT, so we don't need to set it
        String sql = "INSERT INTO bookings (pnr, user_id, trip_id, cls, qty, amount, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, booking.getPnr());
            pstmt.setLong(2, booking.getUserId());
            pstmt.setLong(3, booking.getTripId());
            pstmt.setString(4, booking.getCls());
            pstmt.setInt(5, booking.getQty());
            pstmt.setDouble(6, booking.getAmount());
            pstmt.setString(7, booking.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating booking failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    booking.setId(generatedKeys.getLong(1)); // Set the new ID
                } else {
                    throw new SQLException("Creating booking failed, no ID obtained.");
                }
            }
            return booking;
            
        } catch (SQLException e) {
            System.err.println("Error creating booking: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Gets all bookings for a specific user.
     * Returns a List of Booking objects.
     */
    public List<Booking> getBookingsByUserId(long userId) {
        
        // --- UPDATED SQL with JOINs ---
        String sql = "SELECT " +
                     "  b.*, " +
                     "  t.name AS train_name, " +
                     "  tr.source, " +
                     "  tr.destination, " +
                     "  tr.travel_date " +
                     "FROM bookings b " +
                     "JOIN trips tr ON b.trip_id = tr.id " +
                     "JOIN trains t ON tr.train_id = t.id " +
                     "WHERE b.user_id = ? " +
                     "ORDER BY b.created_at DESC";
        
        List<Booking> bookings = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    // Create the booking object as usual
                    Booking booking = new Booking(
                        rs.getLong("id"),
                        rs.getString("pnr"),
                        rs.getLong("user_id"),
                        rs.getLong("trip_id"),
                        rs.getString("cls"),
                        rs.getInt("qty"),
                        rs.getDouble("amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                    );
                    
                    // --- SET THE NEW FIELDS FROM THE JOIN ---
                    booking.setTrainName(rs.getString("train_name"));
                    booking.setSource(rs.getString("source"));
                    booking.setDestination(rs.getString("destination"));
                    booking.setTravelDate(rs.getDate("travel_date"));
                    
                    bookings.add(booking);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting bookings by user ID: " + e.getMessage());
            e.printStackTrace();
        }
        return bookings;
    }
    /**
     * Updates the status of a specific booking.
     * Returns true if successful, false otherwise.
     */
    public boolean updateBookingStatus(long bookingId, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setLong(2, bookingId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating booking status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Gets a single, complete booking by its PNR number.
     * This is needed for cancellation to find the trip_id and qty.
     * Returns a Booking object or null if not found.
     */
    public Booking getBookingByPnr(String pnr) {
        String sql = "SELECT * FROM bookings WHERE pnr = ?";
        Booking booking = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, pnr);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    booking = new Booking(
                        rs.getLong("id"),
                        rs.getString("pnr"),
                        rs.getLong("user_id"),
                        rs.getLong("trip_id"),
                        rs.getString("cls"),
                        rs.getInt("qty"),
                        rs.getDouble("amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                    );
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting booking by PNR: " + e.getMessage());
            e.printStackTrace();
        }
        return booking;
    }
}
