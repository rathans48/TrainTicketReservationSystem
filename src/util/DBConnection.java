/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Rathan S
 */
public class DBConnection {
    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/train"; // Replace 'your_database_name'
    private static final String USER = "root"; // Replace 'your_username'
    private static final String PASSWORD = "root"; // Replace 'your_password'

    private static Connection connection = null;

    // Static block to load the JDBC driver
    static {
        try {
            // This line is often not strictly necessary for newer JDBC drivers,
            // but it's good practice for older versions or if you encounter issues.
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("MySQL JDBC Driver Registered!");
        } catch (ClassNotFoundException e) {
            System.err.println("Where is your MySQL JDBC Driver? Check your NetBeans Libraries.");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connection established!");
            } catch (SQLException e) {
                System.err.println("Failed to establish database connection.");
                e.printStackTrace();
                throw e; // Re-throw the exception to be handled by the caller
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null; // Set to null after closing
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Failed to close database connection.");
                e.printStackTrace();
            }
        }
    }

    // You can add a main method here for quick testing
    public static void main(String[] args) {
        Connection testConn = null;
        try {
            testConn = DBConnection.getConnection();
            if (testConn != null && !testConn.isClosed()) {
                System.out.println("Successfully connected to the database!");
            }
        } catch (SQLException e) {
            System.err.println("Error during connection test: " + e.getMessage());
        } finally {
            DBConnection.closeConnection();
        }
    }
}
