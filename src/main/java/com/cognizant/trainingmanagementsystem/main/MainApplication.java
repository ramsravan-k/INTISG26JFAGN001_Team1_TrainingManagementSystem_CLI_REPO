package com.cognizant.trainingmanagementsystem.main;

import com.cognizant.trainingmanagementsystem.exception.DuplicateEntryException;
import com.cognizant.trainingmanagementsystem.exception.InvalidDataException;
import com.cognizant.trainingmanagementsystem.exception.RecordNotFoundException;
import com.cognizant.trainingmanagementsystem.model.Course;
import com.cognizant.trainingmanagementsystem.model.Student;
import com.cognizant.trainingmanagementsystem.model.Trainer;
import com.cognizant.trainingmanagementsystem.service.*;

import java.sql.SQLException;
import java.util.Scanner;

public class MainApplication {
    private static Scanner scanner = new Scanner(System.in);
    private static CourseService courseService = new CourseService();
    private static StudentService studentService = new StudentService();
    private static TrainerService trainerService = new TrainerService();
    private static EnrollmentService enrollmentService = new EnrollmentService();
    private static CertificationService certificationService = new CertificationService();

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("    Welcome to Training Management System (TMS)   ");
        System.out.println("==================================================");

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Manage Courses");
            System.out.println("2. Manage Students");
            System.out.println("3. Manage Trainers");
            System.out.println("4. Manage Enrollments");
            System.out.println("5. Manage Certifications");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: manageCourses(); break;
                case 2: manageStudents(); break;
                case 3: manageTrainers(); break;
                case 4: manageEnrollments(); break;
                case 5: manageCertifications(); break;
                case 6:
                    exit = true;
                    System.out.println("Exiting Application...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    private static void manageCourses() {
        while (true) {
            System.out.println("\n-- Manage Courses --");
            System.out.println("1. Add Course\n2. View Course by ID\n3. View All Courses\n4. Remove Course\n5. Back to Main Menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Course Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Description: ");
                        String desc = scanner.nextLine();
                        System.out.print("Enter Duration (days): ");
                        int days = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Fee: ");
                        double fee = Double.parseDouble(scanner.nextLine());
                        
                        Course c = new Course(0, name, desc, days, fee);
                        courseService.createCourse(c);
                        break;
                    case "2":
                        System.out.print("Enter Course ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Course Details: " + courseService.viewCourse(id));
                        break;
                    case "3":
                        System.out.println("---- All Courses ----");
                        courseService.viewAllCourses().forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Enter Course ID to remove: ");
                        courseService.removeCourse(Integer.parseInt(scanner.nextLine()));
                        break;
                    case "5":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (RecordNotFoundException | InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            }
        }
    }

    private static void manageStudents() {
        while (true) {
            System.out.println("\n-- Manage Students --");
            System.out.println("1. Register Student\n2. View Student by ID\n3. View All Students\n4. Remove Student\n5. Back to Main Menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter Phone: ");
                        String phone = scanner.nextLine();
                        
                        Student s = new Student(0, name, email, phone);
                        studentService.registerStudent(s);
                        break;
                    case "2":
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Student Details: " + studentService.viewStudent(id));
                        break;
                    case "3":
                        System.out.println("---- All Students ----");
                        studentService.viewAllStudents().forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Enter Student ID to remove: ");
                        studentService.removeStudent(Integer.parseInt(scanner.nextLine()));
                        break;
                    case "5":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (RecordNotFoundException | InvalidDataException | DuplicateEntryException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            }
        }
    }

    private static void manageTrainers() {
        while (true) {
            System.out.println("\n-- Manage Trainers --");
            System.out.println("1. Add Trainer\n2. View Trainer by ID\n3. View All Trainers\n4. Remove Trainer\n5. Back to Main Menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter Expertise (e.g., Java): ");
                        String exp = scanner.nextLine();
                        
                        Trainer t = new Trainer(0, name, email, exp);
                        trainerService.addTrainer(t);
                        break;
                    case "2":
                        System.out.print("Enter Trainer ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Trainer Details: " + trainerService.viewTrainer(id));
                        break;
                    case "3":
                        System.out.println("---- All Trainers ----");
                        trainerService.viewAllTrainers().forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Enter Trainer ID to remove: ");
                        trainerService.removeTrainer(Integer.parseInt(scanner.nextLine()));
                        break;
                    case "5":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (RecordNotFoundException | InvalidDataException | DuplicateEntryException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            }
        }
    }

    private static void manageEnrollments() {
        while (true) {
            System.out.println("\n-- Manage Enrollments --");
            System.out.println("1. Enroll Student in Course\n2. View Enrollment by ID\n3. View Enrollments by Student\n4. Update Enrollment Status\n5. Back to Main Menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Student ID: ");
                        int sid = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Course ID: ");
                        int cid = Integer.parseInt(scanner.nextLine());
                        enrollmentService.enrollStudent(sid, cid);
                        break;
                    case "2":
                        System.out.print("Enter Enrollment ID: ");
                        int eid = Integer.parseInt(scanner.nextLine());
                        System.out.println("Enrollment Details: " + enrollmentService.viewEnrollment(eid));
                        break;
                    case "3":
                        System.out.print("Enter Student ID: ");
                        int stuId = Integer.parseInt(scanner.nextLine());
                        System.out.println("---- Student Enrollments ----");
                        enrollmentService.viewStudentEnrollments(stuId).forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Enter Enrollment ID: ");
                        int enId = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter new status (ACTIVE/COMPLETED/DROPPED): ");
                        String status = scanner.nextLine();
                        enrollmentService.updateEnrollmentStatus(enId, status.toUpperCase());
                        break;
                    case "5":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (RecordNotFoundException | InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            }
        }
    }

    private static void manageCertifications() {
        while (true) {
            System.out.println("\n-- Manage Certifications --");
            System.out.println("1. Generate Certification for Enrollment\n2. View Certification by ID\n3. Back to Main Menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter Enrollment ID: ");
                        int eid = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Grade (e.g., A, B, C): ");
                        String grade = scanner.nextLine();
                        certificationService.generateCertification(eid, grade);
                        break;
                    case "2":
                        System.out.print("Enter Certification ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Certification Details: " + certificationService.viewCertification(id));
                        break;
                    case "3":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (RecordNotFoundException | InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            }
        }
    }
}
