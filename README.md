# Online Examination System

## About the Project

The **Online Examination System** is a Java-based desktop application developed using Java Swing, JDBC, and MySQL. It allows students to log in, update their profiles, attend multiple-choice examinations, and view their results.

The system includes a countdown timer and automatically submits the examination when the time expires.

## Technologies Used

- Java
- Java Swing (GUI)
- JDBC
- MySQL
- Maven
- IntelliJ IDEA

## Features

- Student Login
- Student Profile Management
- Multiple-Choice Questions (MCQs)
- Single selection using JRadioButton and ButtonGroup
- Next and Previous question navigation
- 30-minute countdown timer
- Automatic exam submission when time expires
- Manual exam submission
- Automatic score calculation
- Result display
- Student answer tracking in MySQL

## Database Setup

1. Open MySQL Workbench.
2. Create the database:

```sql
CREATE DATABASE online_exam;
USE online_exam;
```

3. Create the required tables:

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    display_name VARCHAR(100) NOT NULL
);

CREATE TABLE questions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    question_text VARCHAR(500) NOT NULL,
    option_a VARCHAR(200) NOT NULL,
    option_b VARCHAR(200) NOT NULL,
    option_c VARCHAR(200) NOT NULL,
    option_d VARCHAR(200) NOT NULL,
    correct_answer CHAR(1) NOT NULL
);

CREATE TABLE exam_results (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    score INT NOT NULL,
    total_questions INT NOT NULL,
    time_taken_seconds INT NOT NULL,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE student_answers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    result_id INT NOT NULL,
    question_id INT NOT NULL,
    selected_answer CHAR(1),
    correct_answer CHAR(1) NOT NULL,
    is_correct BOOLEAN NOT NULL,
    FOREIGN KEY (result_id) REFERENCES exam_results(id),
    FOREIGN KEY (question_id) REFERENCES questions(id)
);
```
