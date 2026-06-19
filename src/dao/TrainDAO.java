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
import model.Train;
import util.DBConnection;
/**
 *
 * @author Rathan S
 */
public class TrainDAO {
    /**
     * Adds a new train to the database.
     * Returns true if successful, false otherwise.
     */
    public Train addTrain(Train train) {
        String sql = "INSERT INTO trains (train_no, name, total_seats) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, train.getTrainNo());
            pstmt.setString(2, train.getName());
            pstmt.setInt(3, train.getTotalSeats());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                return null;
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    train.setId(generatedKeys.getLong(1)); // Set the new ID
                    return train; // Return the full object
                } else {
                    return null;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding train: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Gets a specific train by its ID.
     * Returns a Train object or null if not found.
     */
    public Train getTrainById(long id) {
        String sql = "SELECT * FROM trains WHERE id = ?";
        Train train = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    train = new Train(
                        rs.getLong("id"),
                        rs.getString("train_no"),
                        rs.getString("name"),
                        rs.getInt("total_seats")
                    );
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting train by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return train;
    }
    
    /**
     * Gets all trains from the database.
     * Returns a List of Train objects.
     */
    public List<Train> getAllTrains() {
        String sql = "SELECT * FROM trains";
        List<Train> trains = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Train train = new Train(
                    rs.getLong("id"),
                    rs.getString("train_no"),
                    rs.getString("name"),
                    rs.getInt("total_seats")
                );
                trains.add(train);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all trains: " + e.getMessage());
            e.printStackTrace();
        }
        return trains;
    }
    
    public Train getTrainByNumber(String trainNo) {
        String sql = "SELECT * FROM trains WHERE train_no = ?";
        Train train = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, trainNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    train = new Train(
                        rs.getLong("id"),
                        rs.getString("train_no"),
                        rs.getString("name"),
                        rs.getInt("total_seats")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return train;
    }
}
