package com.cognizant.trainingmanagementsystem.model;

import java.time.LocalDate;

public class Certification {
    private int certId;
    private int enrollmentId;
    private LocalDate issueDate;
    private String grade;

    public Certification() {}

    public Certification(int certId, int enrollmentId, LocalDate issueDate, String grade) {
        this.certId = certId;
        this.enrollmentId = enrollmentId;
        this.issueDate = issueDate;
        this.grade = grade;
    }

    public int getCertId() {
        return certId;
    }

    public void setCertId(int certId) {
        this.certId = certId;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Certification [CertID=" + certId + ", EnrollmentID=" + enrollmentId + 
               ", IssueDate=" + issueDate + ", Grade=" + grade + "]";
    }
}
