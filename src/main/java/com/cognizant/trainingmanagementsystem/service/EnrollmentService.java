package com.cognizant.trainingmanagementsystem.service;

import com.cognizant.trainingmanagementsystem.dao.CourseDAO;
import com.cognizant.trainingmanagementsystem.dao.EnrollmentDAO;
import com.cognizant.trainingmanagementsystem.dao.StudentDAO;
import com.cognizant.trainingmanagementsystem.exception.InvalidDataException;
import com.cognizant.trainingmanagementsystem.exception.RecordNotFoundException;
import com.cognizant.trainingmanagementsystem.model.Course;
import com.cognizant.trainingmanagementsystem.model.Enrollment;
import com.cognizant.trainingmanagementsystem.model.Student;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class EnrollmentService {
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();

    public void enrollStudent(int studentId, int courseId) throws SQLException, RecordNotFoundException, InvalidDataException {
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student not found!");
        }

        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            throw new RecordNotFoundException("Course not found!");
        }

        // Check if already enrolled in active course
        List<Enrollment> existingEnrollments = enrollmentDAO.getEnrollmentsByStudentId(studentId);
        for (Enrollment e : existingEnrollments) {
            if (e.getCourseId() == courseId && "ACTIVE".equals(e.getStatus())) {
                throw new InvalidDataException("Student is already actively enrolled in this course");
            }
        }

        Enrollment enrollment = new Enrollment(0, studentId, courseId, LocalDate.now(), "ACTIVE");
        boolean isAdded = enrollmentDAO.addEnrollment(enrollment);
        
        if (isAdded) {
            System.out.println("Student successfully enrolled in course!");
        } else {
            System.out.println("Failed to enroll student.");
        }
    }

    public List<Enrollment> viewStudentEnrollments(int studentId) throws SQLException {
        return enrollmentDAO.getEnrollmentsByStudentId(studentId);
    }
    
    public Enrollment viewEnrollment(int enrollmentId) throws SQLException, RecordNotFoundException {
        Enrollment e = enrollmentDAO.getEnrollmentById(enrollmentId);
        if (e == null) {
            throw new RecordNotFoundException("Enrollment not found");
        }
        return e;
    }

    public void updateEnrollmentStatus(int enrollmentId, String status) throws SQLException, RecordNotFoundException, InvalidDataException {
        if (!status.equals("ACTIVE") && !status.equals("COMPLETED") && !status.equals("DROPPED")) {
            throw new InvalidDataException("Status must be ACTIVE, COMPLETED, or DROPPED");
        }
        
        Enrollment enrollment = enrollmentDAO.getEnrollmentById(enrollmentId);
        if (enrollment == null) {
            throw new RecordNotFoundException("Enrollment not found!");
        }
        
        boolean updated = enrollmentDAO.updateEnrollmentStatus(enrollmentId, status);
        if (updated) {
            System.out.println("Enrollment status updated to " + status);
        } else {
            System.out.println("Failed to update status.");
        }
    }
}
