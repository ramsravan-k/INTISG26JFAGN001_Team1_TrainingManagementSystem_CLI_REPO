package com.cognizant.trainingmanagementsystem.dao;

import com.cognizant.trainingmanagementsystem.model.Certification;
import com.cognizant.trainingmanagementsystem.util.DBConnectionUtil;

import java.sql.*;

public class CertificationDAO {
    public boolean addCertification(Certification cert) throws SQLException {
        String sql = "INSERT INTO certifications (enrollment_id, issue_date, grade) VALUES (?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, cert.getEnrollmentId());
            pstmt.setDate(2, Date.valueOf(cert.getIssueDate()));
            pstmt.setString(3, cert.getGrade());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public Certification getCertificationById(int certId) throws SQLException {
        String sql = "SELECT * FROM certifications WHERE cert_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, certId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Certification(
                    rs.getInt("cert_id"),
                    rs.getInt("enrollment_id"),
                    rs.getDate("issue_date").toLocalDate(),
                    rs.getString("grade")
                );
            }
        }
        return null;
    }

    public Certification getCertificationByEnrollmentId(int enrollmentId) throws SQLException {
        String sql = "SELECT * FROM certifications WHERE enrollment_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, enrollmentId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Certification(
                    rs.getInt("cert_id"),
                    rs.getInt("enrollment_id"),
                    rs.getDate("issue_date").toLocalDate(),
                    rs.getString("grade")
                );
            }
        }
        return null;
    }
}
