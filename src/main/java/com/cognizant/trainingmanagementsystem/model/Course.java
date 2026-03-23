package com.cognizant.trainingmanagementsystem.model;

public class Course {
    private int courseId;
    private String courseName;
    private String description;
    private int durationDays;
    private double fee;

    public Course() {}

    public Course(int courseId, String courseName, String description, int durationDays, double fee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.durationDays = durationDays;
        this.fee = fee;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "Course [ID=" + courseId + ", Name=" + courseName + ", Duration=" + durationDays + " days, Fee=" + fee + "]";
    }
}
