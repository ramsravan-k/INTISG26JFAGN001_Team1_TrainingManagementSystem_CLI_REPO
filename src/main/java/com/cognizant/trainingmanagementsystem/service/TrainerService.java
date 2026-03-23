package com.cognizant.trainingmanagementsystem.service;

import com.cognizant.trainingmanagementsystem.dao.TrainerDAO;
import com.cognizant.trainingmanagementsystem.exception.DuplicateEntryException;
import com.cognizant.trainingmanagementsystem.exception.InvalidDataException;
import com.cognizant.trainingmanagementsystem.exception.RecordNotFoundException;
import com.cognizant.trainingmanagementsystem.model.Trainer;

import java.sql.SQLException;
import java.util.List;

public class TrainerService {
    private TrainerDAO trainerDAO = new TrainerDAO();

    public void addTrainer(Trainer trainer) throws SQLException, InvalidDataException, DuplicateEntryException {
        if (trainer.getName() == null || trainer.getName().trim().isEmpty()) {
            throw new InvalidDataException("Trainer name cannot be empty");
        }
        if (trainer.getEmail() == null || !trainer.getEmail().contains("@")) {
            throw new InvalidDataException("Invalid email format");
        }
        
        Trainer existing = trainerDAO.getTrainerByEmail(trainer.getEmail());
        if (existing != null) {
            throw new DuplicateEntryException("Trainer with this email already exists!");
        }
        
        boolean isAdded = trainerDAO.addTrainer(trainer);
        if (isAdded) {
            System.out.println("Trainer successfully added!");
        } else {
            System.out.println("Failed to add trainer.");
        }
    }

    public Trainer viewTrainer(int trainerId) throws SQLException, RecordNotFoundException {
        Trainer trainer = trainerDAO.getTrainerById(trainerId);
        if (trainer == null) {
            throw new RecordNotFoundException("Trainer with ID " + trainerId + " not found!");
        }
        return trainer;
    }

    public List<Trainer> viewAllTrainers() throws SQLException {
        return trainerDAO.getAllTrainers();
    }

    public void removeTrainer(int trainerId) throws SQLException, RecordNotFoundException {
        if (trainerDAO.getTrainerById(trainerId) == null) {
            throw new RecordNotFoundException("Cannot delete: Trainer not found");
        }
        boolean isDeleted = trainerDAO.deleteTrainer(trainerId);
        if (isDeleted) {
            System.out.println("Trainer successfully deleted.");
        } else {
            System.out.println("Failed to delete trainer.");
        }
    }
}
