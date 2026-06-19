/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package service;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Rathan S
 */
public class AdminService {
    public static void addTrain(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        String trainNo = JOptionPane.showInputDialog(null, "Enter Train Number:");
        String Name = JOptionPane.showInputDialog(null, "Enter Train Name:");
        String from = JOptionPane.showInputDialog(null, "Enter Departure Station:");
        String to = JOptionPane.showInputDialog(null, "Enter Arrival Station:");
        String time = JOptionPane.showInputDialog(null, "Enter Time (HH:MM):");
        String seats = JOptionPane.showInputDialog(null, "Enter Available Seats:");

        if (trainNo != null && from != null && to != null) {
            model.addRow(new Object[]{trainNo, Name, from, to, time, seats});
            JOptionPane.showMessageDialog(null, "Train added successfully!");
        }
    }

    public static void viewTrainDetails(JTable table) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a train to view details.");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        StringBuilder details = new StringBuilder("Train Details:\n");
        for (int i = 0; i < model.getColumnCount(); i++) {
            details.append(model.getColumnName(i)).append(": ").append(model.getValueAt(row, i)).append("\n");
        }
        JOptionPane.showMessageDialog(null, details.toString());
    }

    public static void updateTrain(JTable table) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a train to update.");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) table.getModel();

        String newFrom = JOptionPane.showInputDialog(null, "Enter new Departure Station:", model.getValueAt(row, 1));
        String newTo = JOptionPane.showInputDialog(null, "Enter new Arrival Station:", model.getValueAt(row, 2));
        String newDate = JOptionPane.showInputDialog(null, "Enter new Date:", model.getValueAt(row, 3));
        String newTime = JOptionPane.showInputDialog(null, "Enter new Time:", model.getValueAt(row, 4));
        String newSeats = JOptionPane.showInputDialog(null, "Enter new Seats:", model.getValueAt(row, 5));

        model.setValueAt(newFrom, row, 1);
        model.setValueAt(newTo, row, 2);
        model.setValueAt(newDate, row, 3);
        model.setValueAt(newTime, row, 4);
        model.setValueAt(newSeats, row, 5);

        JOptionPane.showMessageDialog(null, "Train updated successfully!");
    }

    public static void deleteTrain(JTable table) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a train to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this train?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.removeRow(row);
            JOptionPane.showMessageDialog(null, "Train deleted successfully!");
        }
    }
}
