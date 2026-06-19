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
import model.Trip;
import util.DBConnection;
/**
 *
 * @author Rathan S
 */
public class TripDAO {
    /**
     * Finds trips based on source, destination, and date.
     * This is the main search function for users.
     * Returns a List of matching Trip objects.
     */
    public List<Trip> findTrips(String source, String destination, java.sql.Date travelDate) {
        // --- UPDATED SQL with JOIN ---
        String sql = "SELECT trips.*, trains.train_no, trains.name " +
                     "FROM trips " +
                     "JOIN trains ON trips.train_id = trains.id " +
                     "WHERE trips.source = ? AND trips.destination = ? " +
                     "AND trips.travel_date = ? AND trips.seats_available > 0";
        
        List<Trip> trips = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, source);
            pstmt.setString(2, destination);
            pstmt.setDate(3, travelDate);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    // Use the full constructor you made in Trip.java
                    Trip trip = new Trip(
                        rs.getLong("id"),
                        rs.getLong("train_id"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDate("travel_date"),
                        rs.getTime("depart_time"),
                        rs.getTime("arrive_time"),
                        rs.getDouble("fare"),
                        rs.getInt("seats_available")
                    );
                    
                    // --- POPULATE NEW FIELDS ---
                    trip.setTrainNo(rs.getString("train_no"));
                    trip.setTrainName(rs.getString("name"));
                    
                    trips.add(trip);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding trips: " + e.getMessage());
            e.printStackTrace();
        }
        return trips;
    }
    
    /**
     * Gets a single trip by its ID.
     * NOW INCLUDES TRAIN NAME AND NUMBER.
     */
    public Trip getTripById(long tripId) {
        // --- UPDATED SQL with JOIN ---
        String sql = "SELECT trips.*, trains.train_no, trains.name " +
                     "FROM trips " +
                     "JOIN trains ON trips.train_id = trains.id " +
                     "WHERE trips.id = ?";
        
        Trip trip = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, tripId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    trip = new Trip(
                        rs.getLong("id"),
                        rs.getLong("train_id"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDate("travel_date"),
                        rs.getTime("depart_time"),
                        rs.getTime("arrive_time"),
                        rs.getDouble("fare"),
                        rs.getInt("seats_available")
                    );
                    
                    // --- POPULATE NEW FIELDS ---
                    trip.setTrainNo(rs.getString("train_no"));
                    trip.setTrainName(rs.getString("name"));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting trip by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return trip;
    }
    
    /**
     * Updates the available seats for a trip.
     * This is CRITICAL for the booking process.
     * Returns true if successful, false otherwise.
     */
    public boolean updateAvailableSeats(long tripId, int seatsToBook) {
        // This query atomically updates seats only if enough are available
        String sql = "UPDATE trips SET seats_available = seats_available - ? WHERE id = ? AND seats_available >= ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, seatsToBook);
            pstmt.setLong(2, tripId);
            pstmt.setInt(3, seatsToBook); // Check if seats_available is >= seatsToBook
            
            int affectedRows = pstmt.executeUpdate();
            
            // If affectedRows is 0, it means the WHERE condition failed 
            // (i.e., not enough seats were available)
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating available seats: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Adds seats back to a trip when a booking is cancelled.
     * This is the reverse of updateAvailableSeats.
     * Returns true if successful, false otherwise.
     */
    public boolean addBackSeats(long tripId, int seatsToAdd) {
        String sql = "UPDATE trips SET seats_available = seats_available + ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, seatsToAdd);
            pstmt.setLong(2, tripId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding back seats: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Gets all available trips from today onwards.
     * Returns a List of matching Trip objects.
     */
    public List<Trip> getAllAvailableTrips() {
        // Gets all trips from today onwards with seats available
        String sql = "SELECT trips.*, trains.train_no, trains.name " +
                     "FROM trips " +
                     "JOIN trains ON trips.train_id = trains.id " +
                     "WHERE trips.travel_date >= CURDATE() AND trips.seats_available > 0 " +
                     "ORDER BY trips.travel_date, trips.depart_time";
        
        List<Trip> trips = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Trip trip = new Trip(
                        rs.getLong("id"),
                        rs.getLong("train_id"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDate("travel_date"),
                        rs.getTime("depart_time"),
                        rs.getTime("arrive_time"),
                        rs.getDouble("fare"),
                        rs.getInt("seats_available")
                    );
                    
                    // Don't forget to populate the JOINed fields!
                    trip.setTrainNo(rs.getString("train_no"));
                    trip.setTrainName(rs.getString("name"));
                    
                    trips.add(trip);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all available trips: " + e.getMessage());
            e.printStackTrace();
        }
        return trips;
    }
    
    public boolean addTrip(Trip trip) {
        String sql = "INSERT INTO trips (train_id, source, destination, travel_date, depart_time, arrive_time, fare, seats_available) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, trip.getTrainId());
            pstmt.setString(2, trip.getSource());
            pstmt.setString(3, trip.getDestination());
            java.util.Date utilTravelDate = trip.getTravelDate();
            java.sql.Date sqlTravelDate = new java.sql.Date(utilTravelDate.getTime());
            pstmt.setDate(4, sqlTravelDate);
            pstmt.setTime(5, trip.getDepartTime());
            pstmt.setTime(6, trip.getArriveTime());
            pstmt.setDouble(7, trip.getFare());
            pstmt.setInt(8, trip.getSeatsAvailable());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding trip: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteTrip(long tripId) {
        String sql = "DELETE FROM trips WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, tripId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting trip: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateTrip(Trip trip) {
        String sql = "UPDATE trips SET " +
                     "train_id = ?, " +
                     "source = ?, " +
                     "destination = ?, " +
                     "travel_date = ?, " +
                     "depart_time = ?, " +
                     "arrive_time = ?, " +
                     "fare = ?, " +
                     "seats_available = ? " +
                     "WHERE id = ?"; // <-- Update based on the Trip's ID
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, trip.getTrainId());
            pstmt.setString(2, trip.getSource());
            pstmt.setString(3, trip.getDestination());
            
            // Convert java.util.Date to java.sql.Date
            java.util.Date utilTravelDate = trip.getTravelDate();
            java.sql.Date sqlTravelDate = new java.sql.Date(utilTravelDate.getTime());
            pstmt.setDate(4, sqlTravelDate);
            
            pstmt.setTime(5, trip.getDepartTime());
            pstmt.setTime(6, trip.getArriveTime());
            pstmt.setDouble(7, trip.getFare());
            pstmt.setInt(8, trip.getSeatsAvailable());
            pstmt.setLong(9, trip.getId()); // <-- Set the ID for the WHERE clause
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating trip: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
