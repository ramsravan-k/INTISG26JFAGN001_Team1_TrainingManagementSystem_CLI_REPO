package com.cognizant.trainingmanagementsystem.dao;

import com.cognizant.trainingmanagementsystem.model.Trainer;
import com.cognizant.trainingmanagementsystem.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainerDAO {
    public boolean addTrainer(Trainer trainer) throws SQLException {
        String sql = "INSERT INTO trainers (name, email, expertise) VALUES (?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, trainer.getName());
            pstmt.setString(2, trainer.getEmail());
            pstmt.setString(3, trainer.getExpertise());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public Trainer getTrainerById(int trainerId) throws SQLException {
        String sql = "SELECT * FROM trainers WHERE trainer_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, trainerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Trainer(
                    rs.getInt("trainer_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("expertise")
                );
            }
        }
        return null;
    }

    public Trainer getTrainerByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM trainers WHERE email = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Trainer(
                    rs.getInt("trainer_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("expertise")
                );
            }
        }
        return null;
    }

    public List<Trainer> getAllTrainers() throws SQLException {
        List<Trainer> trainers = new ArrayList<>();
        String sql = "SELECT * FROM trainers";
        
        try (Connection conn = DBConnectionUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                trainers.add(new Trainer(
                    rs.getInt("trainer_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("expertise")
                ));
            }
        }
        return trainers;
    }

    public boolean deleteTrainer(int trainerId) throws SQLException {
        String sql = "DELETE FROM trainers WHERE trainer_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, trainerId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }
}
