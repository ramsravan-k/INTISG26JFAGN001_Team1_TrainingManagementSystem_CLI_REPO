# 📚 Training Management System

A simple **command-line (CLI) application** built using **Core Java, JDBC, MySQL, and Maven**.

This project helps manage training programs — you can add courses, register students, assign trainers, enroll students into courses, and generate certificates once they complete a course.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Core application logic |
| JDBC | Connecting Java to MySQL database |
| MySQL | Storing all the data (courses, students, etc.) |
| Maven | Managing project build and dependencies |

---

## 📦 What This Project Does

The app runs in your terminal and gives you a simple menu to manage five things:

1. **Courses** — Add, view, or remove training courses
2. **Students** — Register students with their name, email, and phone
3. **Trainers** — Add trainers along with their area of expertise
4. **Enrollments** — Enroll a student into a course and track whether they're Active, Completed, or Dropped
5. **Certifications** — Generate a certificate for a student who has completed a course

    - **Course**: Add, View by ID, View All, Remove.
    - **Student**: Register, View by ID, View All, Remove.
    - **Trainer**: Add, View, View All, Remove.
    - **Enrollment**: Enroll student in course, View by ID, View by Student, Update Status.
    - **Certification**: Generate for completed enrollment, View by ID.

---

## 🗂️ Project Structure

```
trainingmanagementsystem/
├── pom.xml                          ← Maven config (has MySQL dependency)
├── src/main/resources/
│   └── schema.sql                   ← SQL script to create the database & tables
└── src/main/java/com/cognizant/trainingmanagementsystem/
    ├── model/                       ← Entity classes (Course, Student, etc.)
    ├── dao/                         ← Database operations (insert, select, delete)
    ├── service/                     ← Business logic & validations
    ├── exception/                   ← Custom exception classes
    ├── util/                        ← DB connection helper
    └── main/
        └── MainApplication.java     ← Entry point — the CLI menu starts here
```

---

## 🗄️ Database Design

We use a relational MySQL database `tms_db`. The full schema is in `src/main/resources/schema.sql`.
- `courses` (course_id, course_name, description, duration_days, fee)
- `students` (student_id, name, email, phone)
- `trainers` (trainer_id, name, email, expertise)
- `enrollments` (enrollment_id, student_id (FK), course_id (FK), enrollment_date, status)
- `certifications` (cert_id, enrollment_id (FK), issue_date, grade)

> Enrollments connect students and courses using foreign keys.  
> Certifications can only be generated for enrollments marked as `COMPLETED`.

---

## 🚀 How to Run This Project

### Step 1: Set Up the Database
- Open MySQL Workbench or your MySQL terminal
- Run the file `src/main/resources/schema.sql` — this creates the database, tables, and some sample data

### Step 2: Update DB Credentials
- Open `src/main/java/.../util/DBConnectionUtil.java`
- Change the `USER` and `PASSWORD` fields if your MySQL username/password is different from `root`/`root`

### Step 3: Build the Project
```bash
mvn clean compile
```

### Step 4: Run the Application
```bash
mvn exec:java -Dexec.mainClass="com.cognizant.trainingmanagementsystem.main.MainApplication"
```

---

## 💻 Sample Output

```
==================================================
    Welcome to Training Management System (TMS)
==================================================

--- MAIN MENU ---
1. Manage Courses
2. Manage Students
3. Manage Trainers
4. Manage Enrollments
5. Manage Certifications
6. Exit
Enter your choice: 1

-- Manage Courses --
1. Add Course
2. View Course by ID
3. View All Courses
4. Remove Course
5. Back to Main Menu
Choice: 1
Enter Course Name: Java Mastery
Enter Description: Complete Java training
Enter Duration (days): 45
Enter Fee: 20000
Course successfully added!
```

---

