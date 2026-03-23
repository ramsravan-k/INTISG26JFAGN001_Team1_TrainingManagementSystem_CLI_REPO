CREATE DATABASE IF NOT EXISTS tms_db;
USE tms_db;

CREATE TABLE courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    duration_days INT,
    fee DECIMAL(10, 2)
);

CREATE TABLE trainers (
    trainer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    expertise VARCHAR(100)
);

CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15)
);

CREATE TABLE enrollments (
    enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    status VARCHAR(20), -- 'ACTIVE', 'COMPLETED', 'DROPPED'
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

CREATE TABLE certifications (
    cert_id INT AUTO_INCREMENT PRIMARY KEY,
    enrollment_id INT,
    issue_date DATE,
    grade VARCHAR(10),
    FOREIGN KEY (enrollment_id) REFERENCES enrollments(enrollment_id)
);

-- Sample Data
INSERT INTO courses (course_name, description, duration_days, fee) VALUES
('Java Full Stack', 'Learn Java, Spring, React', 90, 50000.00),
('Data Science', 'Python, Machine Learning, AI', 120, 75000.00);

INSERT INTO trainers (name, email, expertise) VALUES
('John Doe', 'john.doe@cognizant.com', 'Java'),
('Jane Smith', 'jane.smith@cognizant.com', 'Python');

INSERT INTO students (name, email, phone) VALUES
('Alice Brown', 'alice@gmail.com', '9876543210'),
('Bob Martin', 'bob@gmail.com', '9876543211');
