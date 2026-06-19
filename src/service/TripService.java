/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package service;

import dao.TrainDAO;
import dao.TripDAO;
import java.util.List;
import model.Train;
import model.Trip;
/**
 *
 * @author Rathan S
 */
public class TripService {
    private TripDAO tripDAO;
    private TrainDAO trainDAO; // Often needed for related info

    public TripService() {
        this.tripDAO = new TripDAO();
        this.trainDAO = new TrainDAO();
    }
    
    /**
     * Searches for available trips.
     * @param source The starting station
     * @param destination The destination station
     * @param utilDate The java.util.Date from a JCalendar or JDateChooser
     * @return A List of available Trip objects
     */
    public List<Trip> searchTrips(String source, String destination, java.util.Date utilDate) {
        
        // 1. Validation
        if (source == null || source.trim().isEmpty() ||
            destination == null || destination.trim().isEmpty() ||
            utilDate == null) {
            System.err.println("Source, destination, and date are required.");
            return new java.util.ArrayList<>(); // Return empty list
        }
        
        // 2. CRITICAL: Convert java.util.Date to java.sql.Date
        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
        
        // 3. Call the DAO
        return tripDAO.findTrips(source, destination, sqlDate);
    }
    
    /**
     * Gets a single trip by its ID.
     * @param tripId The ID of the trip
     * @return A Trip object, or null if not found
     */
    public Trip getTripById(long tripId) {
        if (tripId <= 0) {
            return null;
        }
        return tripDAO.getTripById(tripId);
    }
    /**
     * Gets all available trips from today onwards.
     * @return A List of all available Trip objects
     */
    public List<Trip> getAllAvailableTrips() {
        // For now, the service just calls the DAO. 
        // You could add caching logic here later if you wanted.
        return tripDAO.getAllAvailableTrips();
    }
    
    public boolean addTrip(Trip trip) {
        // You could add validation here
        return tripDAO.addTrip(trip);
    }
    
    public boolean deleteTrip(long tripId) {
        // You might add checks here, e.g., don't delete trips with active bookings
        return tripDAO.deleteTrip(tripId);
    }
    
    public boolean updateTrip(Trip trip) {
        // You could add validation here
        if (trip == null || trip.getId() <= 0) {
            return false;
        }
        return tripDAO.updateTrip(trip);
    }
}
