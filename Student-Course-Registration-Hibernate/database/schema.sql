CREATE DATABASE IF NOT EXISTS course_registration_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE course_registration_db;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    mobile VARCHAR(20) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS admins (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS courses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    instructor VARCHAR(100) NOT NULL,
    duration VARCHAR(50) NOT NULL,
    total_seats INT UNSIGNED NOT NULL,
    available_seats INT UNSIGNED NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_course_seats
        CHECK (available_seats <= total_seats),
    CONSTRAINT uq_course_name_instructor
        UNIQUE (name, instructor)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS registrations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_student_course
        UNIQUE (student_id, course_id),

    CONSTRAINT fk_registration_student
        FOREIGN KEY (student_id) REFERENCES students(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_registration_course
        FOREIGN KEY (course_id) REFERENCES courses(id)
        ON DELETE RESTRICT
) ENGINE=InnoDB;

INSERT IGNORE INTO courses
(name, instructor, duration, total_seats, available_seats)
VALUES
('Java Programming', 'Prof. Sharma', '8 Weeks', 30, 30),
('Web Development', 'Prof. Mehta', '10 Weeks', 25, 25),
('Database Management', 'Prof. Patel', '6 Weeks', 20, 20),
('Python Programming', 'Prof. Desai', '8 Weeks', 30, 30),
('Data Structures', 'Prof. Shah', '12 Weeks', 25, 25),
('Cloud Computing', 'Prof. Kulkarni', '10 Weeks', 20, 20);