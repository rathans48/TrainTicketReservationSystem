/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

import java.sql.Time;
import java.util.Date;

/**
 *
 * @author Rathan S
 */
public class Trip {
    private long id;
    private long trainId;
    private String source;
    private String destination;
    private Date travelDate;
    private Time departTime;
    private Time arriveTime;
    private double fare;
    private int seatsAvailable;
    private String trainNo;
    private String trainName;
    
    // We can also store the Train object itself for convenience
    // private Train train; 

    // Default constructor
    public Trip() {
    }

    // Constructor for creating a new trip
    public Trip(long trainId, String source, String destination, Date travelDate, 
                Time departTime, Time arriveTime, double fare, int seatsAvailable) {
        this.trainId = trainId;
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
        this.departTime = departTime;
        this.arriveTime = arriveTime;
        this.fare = fare;
        this.seatsAvailable = seatsAvailable;
    }

    // Full constructor for fetching from DB
    public Trip(long id, long trainId, String source, String destination, Date travelDate, 
                Time departTime, Time arriveTime, double fare, int seatsAvailable) {
        this.id = id;
        this.trainId = trainId;
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
        this.departTime = departTime;
        this.arriveTime = arriveTime;
        this.fare = fare;
        this.seatsAvailable = seatsAvailable;
    }

    // --- Getters and Setters ---

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getTrainId() {
        return trainId;
    }

    public void setTrainId(long trainId) {
        this.trainId = trainId;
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

    public Time getDepartTime() {
        return departTime;
    }

    public void setDepartTime(Time departTime) {
        this.departTime = departTime;
    }

    public Time getArriveTime() {
        return arriveTime;
    }

    public void setArriveTime(Time arriveTime) {
        this.arriveTime = arriveTime;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }
    
    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }
}
