/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

import java.sql.Timestamp;
import java.util.Date;

/**
 *
 * @author Rathan S
 */
public class Booking {
    private long id;
    private String pnr;
    private long userId;
    private long tripId;
    private String cls;
    private int qty;
    private double amount;
    private String status;
    private Timestamp createdAt;
    private String trainName;
    private String source;
    private String destination;
    private Date travelDate;

    // Optional: to hold related objects
    // private User user;
    // private Trip trip;
    // private List<Passenger> passengers;

    // Default constructor
    public Booking() {
    }

    // Constructor for creating a new booking
    public Booking(String pnr, long userId, long tripId, String cls, int qty, double amount, String status) {
        this.pnr = pnr;
        this.userId = userId;
        this.tripId = tripId;
        this.cls = cls;
        this.qty = qty;
        this.amount = amount;
        this.status = status;
    }

    // Full constructor for fetching from DB
    public Booking(long id, String pnr, long userId, long tripId, String cls, int qty, double amount, String status, Timestamp createdAt) {
        this.id = id;
        this.pnr = pnr;
        this.userId = userId;
        this.tripId = tripId;
        this.cls = cls;
        this.qty = qty;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    // --- Getters and Setters ---

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPnr() {
        return pnr;
    }

    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getTripId() {
        return tripId;
    }

    public void setTripId(long tripId) {
        this.tripId = tripId;
    }

    public String getCls() {
        return cls;
    }

    public void setCls(String cls) {
        this.cls = cls;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(Date travelDate) {
        this.travelDate = travelDate;
    }
}
