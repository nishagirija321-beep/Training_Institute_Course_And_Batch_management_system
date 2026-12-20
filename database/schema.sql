CREATE DATABASE IF NOT EXISTS training_institute CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE training_institute;
CREATE TABLE IF NOT EXISTS courses (
 course_id BIGINT PRIMARY KEY AUTO_INCREMENT, course_code VARCHAR(30) NOT NULL UNIQUE,
 title VARCHAR(120) NOT NULL, category VARCHAR(80) NOT NULL, duration_hours INT NOT NULL,
 fee DECIMAL(10,2) NOT NULL, description VARCHAR(1000), active BOOLEAN NOT NULL DEFAULT TRUE,
 CONSTRAINT chk_course_duration CHECK (duration_hours > 0), CONSTRAINT chk_course_fee CHECK (fee >= 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS trainers (
 trainer_id BIGINT PRIMARY KEY AUTO_INCREMENT, trainer_code VARCHAR(30) NOT NULL UNIQUE,
 full_name VARCHAR(120) NOT NULL, email VARCHAR(150) NOT NULL UNIQUE, phone VARCHAR(25),
 expertise VARCHAR(150) NOT NULL, active BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS students (
 student_id BIGINT PRIMARY KEY AUTO_INCREMENT, student_code VARCHAR(30) NOT NULL UNIQUE,
 full_name VARCHAR(120) NOT NULL, email VARCHAR(150) NOT NULL UNIQUE, phone VARCHAR(25),
 qualification VARCHAR(120), registration_date DATE NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS batches (
 batch_id BIGINT PRIMARY KEY AUTO_INCREMENT, batch_code VARCHAR(30) NOT NULL UNIQUE,
 course_id BIGINT NOT NULL, trainer_id BIGINT NOT NULL, start_date DATE NOT NULL, end_date DATE NOT NULL,
 mode VARCHAR(20) NOT NULL, capacity INT NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'PLANNED',
 CONSTRAINT fk_batch_course FOREIGN KEY(course_id) REFERENCES courses(course_id),
 CONSTRAINT fk_batch_trainer FOREIGN KEY(trainer_id) REFERENCES trainers(trainer_id),
 CONSTRAINT chk_batch_capacity CHECK(capacity > 0), CONSTRAINT chk_batch_dates CHECK(end_date >= start_date)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS enrolments (
 enrollment_id BIGINT PRIMARY KEY AUTO_INCREMENT, student_id BIGINT NOT NULL, batch_id BIGINT NOT NULL,
 enrollment_date DATE NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'ENROLLED',
 attendance_percentage DECIMAL(5,2) NOT NULL DEFAULT 0, remarks VARCHAR(500),
 CONSTRAINT fk_enrolment_student FOREIGN KEY(student_id) REFERENCES students(student_id),
 CONSTRAINT fk_enrolment_batch FOREIGN KEY(batch_id) REFERENCES batches(batch_id),
 CONSTRAINT chk_attendance CHECK(attendance_percentage >= 0 AND attendance_percentage <= 100),
 INDEX idx_enrolment_batch_status(batch_id,status), INDEX idx_enrolment_student(student_id)
) ENGINE=InnoDB;
