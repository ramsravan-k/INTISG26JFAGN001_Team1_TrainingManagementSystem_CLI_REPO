package com.cognizant.trainingmanagementsystem.service;

import com.cognizant.trainingmanagementsystem.dao.CertificationDAO;
import com.cognizant.trainingmanagementsystem.dao.EnrollmentDAO;
import com.cognizant.trainingmanagementsystem.exception.InvalidDataException;
import com.cognizant.trainingmanagementsystem.exception.RecordNotFoundException;
import com.cognizant.trainingmanagementsystem.model.Certification;
import com.cognizant.trainingmanagementsystem.model.Enrollment;

import java.sql.SQLException;
import java.time.LocalDate;

public class CertificationService {
    private CertificationDAO certificationDAO = new CertificationDAO();
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    public void generateCertification(int enrollmentId, String grade) throws SQLException, RecordNotFoundException, InvalidDataException {
        if (grade == null || grade.trim().isEmpty()) {
            throw new InvalidDataException("Grade cannot be empty");
        }

        Enrollment enrollment = enrollmentDAO.getEnrollmentById(enrollmentId);
        if (enrollment == null) {
            throw new RecordNotFoundException("Enrollment not found!");
        }

        if (!"COMPLETED".equals(enrollment.getStatus())) {
            throw new InvalidDataException("Cannot generate certification: Enrollment status is not COMPLETED");
        }

        Certification existingCert = certificationDAO.getCertificationByEnrollmentId(enrollmentId);
        if (existingCert != null) {
            System.out.println("Certification already exists for this enrollment! Certificate ID: " + existingCert.getCertId());
            return;
        }

        Certification cert = new Certification(0, enrollmentId, LocalDate.now(), grade);
        boolean isAdded = certificationDAO.addCertification(cert);
        
        if (isAdded) {
            System.out.println("Certification successfully generated!");
        } else {
            System.out.println("Failed to generate certification.");
        }
    }

    public Certification viewCertification(int certId) throws SQLException, RecordNotFoundException {
        Certification cert = certificationDAO.getCertificationById(certId);
        if (cert == null) {
            throw new RecordNotFoundException("Certification not found!");
        }
        return cert;
    }
}
