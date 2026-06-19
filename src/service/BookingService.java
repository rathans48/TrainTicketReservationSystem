/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package service;

import dao.BookingDAO;
import dao.PassengerDAO;
import dao.TripDAO;
import java.util.List;
import java.util.UUID;
import model.Booking;
import model.Passenger;
import model.Trip;
/**
 *
 * @author Rathan S
 */
public class BookingService {
    private BookingDAO bookingDAO;
    private PassengerDAO passengerDAO;
    private TripDAO tripDAO;

    public BookingService() {
        this.bookingDAO = new BookingDAO();
        this.passengerDAO = new PassengerDAO();
        this.tripDAO = new TripDAO();
    }
    
    /**
     * Attempts to create a new booking. This is the main booking logic.
     * @param userId The ID of the user booking
     * @param tripId The ID of the trip being booked
     * @param cls The class (e.g., "Sleeper", "AC")
     * @param passengers A List of Passenger objects to be booked
     * @return The created Booking object with PNR, or null on failure
     */
    public Booking createBooking(long userId, long tripId, String cls, List<Passenger> passengers) {
        
        // 1. Validate inputs
        if (userId <= 0 || tripId <= 0 || passengers == null || passengers.isEmpty()) {
            System.err.println("Invalid booking request.");
            return null;
        }
        
        int numPassengers = passengers.size();
        
        // 2. Get the trip and check for seat availability
        Trip trip = tripDAO.getTripById(tripId);
        if (trip == null) {
            System.err.println("Trip not found.");
            return null;
        }
        
        if (trip.getSeatsAvailable() < numPassengers) {
            System.err.println("Not enough seats available.");
            return null;
        }
        
        // --- START OF "TRANSACTION" ---
        // In a real app, you'd disable auto-commit on the connection here
        
        // 3. Attempt to update (decrement) the seat count
        boolean seatsUpdated = tripDAO.updateAvailableSeats(tripId, numPassengers);
        
        if (!seatsUpdated) {
            // This means someone else booked the seats in the last millisecond
            System.err.println("Failed to reserve seats. Please try again.");
            return null;
        }
        
        // 4. Seats are reserved! Now create the booking record.
        double baseFare = trip.getFare();
        double classMultiplier = getClassMultiplier(cls); // Call our new helper
        double totalAmount = (baseFare * classMultiplier) * numPassengers;
        String pnr = "TRS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        Booking newBooking = new Booking();
        newBooking.setUserId(userId);
        newBooking.setTripId(tripId);
        newBooking.setPnr(pnr);
        newBooking.setCls(cls);
        newBooking.setQty(numPassengers);
        newBooking.setAmount(totalAmount);
        newBooking.setStatus("CONFIRMED");

        Booking createdBooking = bookingDAO.createBooking(newBooking);
        
        if (createdBooking == null) {
            // This is bad! Seats were updated but booking failed.
            // In a real app, you would ROLLBACK the seat update.
            System.err.println("CRITICAL ERROR: Failed to create booking record after reserving seats.");
            // You'd need a method to "addBack" the seats, e.g., tripDAO.updateAvailableSeats(tripId, -numPassengers);
            return null;
        }
        
        // 5. Add all passengers to the database
        for (Passenger p : passengers) {
            p.setBookingId(createdBooking.getId()); // Set the new booking ID
            passengerDAO.addPassenger(p);
            // We'll assume this works for now. In a real app, you'd check for failure
        }
        
        // --- END OF "TRANSACTION" ---
        // In a real app, you'd commit the connection here
        
        System.out.println("Booking successful! PNR: " + createdBooking.getPnr());
        return createdBooking;
    }
    
    /**
     * Gets all bookings for a specific user.
     * @param userId The user's ID
     * @return A List of their Bookings
     */
    public List<Booking> getBookingHistory(long userId) {
        return bookingDAO.getBookingsByUserId(userId);
    }
    /**
     * Handles the business logic for cancelling a booking.
     * @param pnr The PNR of the booking to cancel.
     * @return true if cancellation was successful, false otherwise.
     */
    public boolean cancelBooking(String pnr) {
        // 1. Get the full booking details using the PNR
        Booking booking = bookingDAO.getBookingByPnr(pnr);
        
        if (booking == null) {
            System.err.println("Cancellation failed: No booking found with PNR " + pnr);
            return false;
        }
        
        if (booking.getStatus().equals("CANCELLED")) {
            System.err.println("Cancellation failed: Booking is already cancelled.");
            return false;
        }

        // --- This is our "Transaction" ---
        // 2. Add the seats back to the trip
        boolean seatsAddedBack = tripDAO.addBackSeats(booking.getTripId(), booking.getQty());
        
        if (!seatsAddedBack) {
            // This is a critical error!
            System.err.println("CRITICAL ERROR: Failed to add seats back for trip " + booking.getTripId());
            // In a real app with DB transactions, we would roll back here.
            // For now, we'll stop and report failure.
            return false;
        }
        
        // 3. Update the booking status to "CANCELLED"
        boolean statusUpdated = bookingDAO.updateBookingStatus(booking.getId(), "CANCELLED");
        
        if (!statusUpdated) {
            // Also a critical error!
            System.err.println("CRITICAL ERROR: Seats were added back, but booking status was not updated for " + pnr);
            // We are in an inconsistent state, but we must report failure.
            return false;
        }
        
        // 4. If both steps succeeded
        System.out.println("Successfully cancelled booking " + pnr);
        return true;
    }
    
    private double getClassMultiplier(String cls) {
        // You can adjust these multipliers based on your project rules
        if (cls.contains("First AC")) {
            return 3.0; // 3x the base fare
        } else if (cls.contains("Second Sitting")) {
            return 1.2; // 1.2x the base fare
        } else if (cls.contains("Sleeper")) {
            return 1.5; // 1.5x the base fare
        } else if (cls.contains("General")) {
            return 1.0; // Base fare
        }
        return 1.0; // Default to base fare if unknown
    }
}
