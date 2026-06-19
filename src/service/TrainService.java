/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package service;

import dao.TrainDAO;
import java.util.List;
import model.Train;
/**
 *
 * @author Rathan S
 */
public class TrainService {
    private TrainDAO trainDAO;
    
    public TrainService() {
        this.trainDAO = new TrainDAO();
    }
    
    /**
     * Gets a list of all trains in the system.
     * @return A List of Train objects.
     */
    public List<Train> getAllTrains() {
        return trainDAO.getAllTrains();
    }
    
    /**
     * Adds a new train to the system. (Admin Function)
     * @param trainNo The unique train number
     * @param name The name of the train
     * @param totalSeats The total capacity
     * @return true if successful, false otherwise
     */
    public Train addTrain(String trainNo, String name, int totalSeats) {
        if (trainNo == null || trainNo.trim().isEmpty() || 
            name == null || name.trim().isEmpty() || totalSeats <= 0) {
            System.err.println("Invalid train data.");
            return null;
        }
        
        Train train = new Train(trainNo, name, totalSeats);
        return trainDAO.addTrain(train);
    }
    
    public Train getTrainById(long id) {
        return trainDAO.getTrainById(id);
    }
    
    public Train getTrainByNumber(String trainNo) {
        if (trainNo == null || trainNo.trim().isEmpty()) {
            return null;
        }
        return trainDAO.getTrainByNumber(trainNo);
    }
}
