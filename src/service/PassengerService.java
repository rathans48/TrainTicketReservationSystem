/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package service;

import dao.PassengerDAO;
import java.util.List;
import model.Passenger;
/**
 *
 * @author Rathan S
 */
public class PassengerService {
    private PassengerDAO passengerDAO;
    
    public PassengerService() {
        this.passengerDAO = new PassengerDAO();
    }
    
    /**
     * Gets all passengers associated with a single booking.
     * @param bookingId The ID of the booking
     * @return A List of Passenger objects
     */
    public List<Passenger> getPassengersForBooking(long bookingId) {
        return passengerDAO.getPassengersByBookingId(bookingId);
    }
}
