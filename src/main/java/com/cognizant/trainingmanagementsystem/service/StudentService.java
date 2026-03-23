package com.cognizant.trainingmanagementsystem.service;

import com.cognizant.trainingmanagementsystem.dao.StudentDAO;
import com.cognizant.trainingmanagementsystem.exception.DuplicateEntryException;
import com.cognizant.trainingmanagementsystem.exception.InvalidDataException;
import com.cognizant.trainingmanagementsystem.exception.RecordNotFoundException;
import com.cognizant.trainingmanagementsystem.model.Student;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private StudentDAO studentDAO = new StudentDAO();

    public void registerStudent(Student student) throws SQLException, InvalidDataException, DuplicateEntryException {
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new InvalidDataException("Student name cannot be empty");
        }
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new InvalidDataException("Invalid email format");
        }
        
        Student existing = studentDAO.getStudentByEmail(student.getEmail());
        if (existing != null) {
            throw new DuplicateEntryException("Student with this email already exists!");
        }
        
        boolean isAdded = studentDAO.addStudent(student);
        if (isAdded) {
            System.out.println("Student successfully registered!");
        } else {
            System.out.println("Failed to register student.");
        }
    }

    public Student viewStudent(int studentId) throws SQLException, RecordNotFoundException {
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RecordNotFoundException("Student with ID " + studentId + " not found!");
        }
        return student;
    }

    public List<Student> viewAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public void removeStudent(int studentId) throws SQLException, RecordNotFoundException {
        if (studentDAO.getStudentById(studentId) == null) {
            throw new RecordNotFoundException("Cannot delete: Student not found");
        }
        boolean isDeleted = studentDAO.deleteStudent(studentId);
        if (isDeleted) {
            System.out.println("Student successfully deleted.");
        } else {
            System.out.println("Failed to delete student. They may have active enrollments.");
        }
    }
}
