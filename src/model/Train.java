/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

/**
 *
 * @author Rathan S
 */
public class Train {
    private long id;
    private String trainNo;
    private String name;
    private int totalSeats;

    // Default constructor
    public Train() {
    }

    // Constructor for creating a new train
    public Train(String trainNo, String name, int totalSeats) {
        this.trainNo = trainNo;
        this.name = name;
        this.totalSeats = totalSeats;
    }

    // Constructor for fetching a train from DB (full)
    public Train(long id, String trainNo, String name, int totalSeats) {
        this.id = id;
        this.trainNo = trainNo;
        this.name = name;
        this.totalSeats = totalSeats;
    }

    // --- Getters and Setters ---

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }
}
