package com.cognizant.trainingmanagementsystem.service;

import com.cognizant.trainingmanagementsystem.dao.CourseDAO;
import com.cognizant.trainingmanagementsystem.exception.InvalidDataException;
import com.cognizant.trainingmanagementsystem.exception.RecordNotFoundException;
import com.cognizant.trainingmanagementsystem.model.Course;

import java.sql.SQLException;
import java.util.List;

public class CourseService {
    private CourseDAO courseDAO = new CourseDAO();

    public void createCourse(Course course) throws SQLException, InvalidDataException {
        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            throw new InvalidDataException("Course name cannot be empty");
        }
        if (course.getDurationDays() <= 0) {
            throw new InvalidDataException("Duration must be greater than 0");
        }
        if (course.getFee() < 0) {
            throw new InvalidDataException("Fee cannot be negative");
        }
        
        boolean isAdded = courseDAO.addCourse(course);
        if (isAdded) {
            System.out.println("Course successfully added!");
        } else {
            System.out.println("Failed to add course.");
        }
    }

    public Course viewCourse(int courseId) throws SQLException, RecordNotFoundException {
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            throw new RecordNotFoundException("Course with ID " + courseId + " not found!");
        }
        return course;
    }

    public List<Course> viewAllCourses() throws SQLException {
        return courseDAO.getAllCourses();
    }

    public void removeCourse(int courseId) throws SQLException, RecordNotFoundException {
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            throw new RecordNotFoundException("Cannot delete: Course not found");
        }
        boolean isDeleted = courseDAO.deleteCourse(courseId);
        if (isDeleted) {
            System.out.println("Course successfully deleted.");
        } else {
            System.out.println("Failed to delete course. It may be associated with existing enrollments.");
        }
    }
}
