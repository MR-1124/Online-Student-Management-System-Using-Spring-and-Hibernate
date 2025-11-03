-- Online Student Management System Database Schema
-- MySQL 8.0 Compatible

CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

-- Students table
CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    date_of_birth DATE,
    enrollment_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Courses table
CREATE TABLE IF NOT EXISTS courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_code VARCHAR(20) UNIQUE NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    description TEXT,
    credits INT,
    fee DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Student-Course relationship table (Many-to-Many)
CREATE TABLE IF NOT EXISTS student_courses (
    student_id BIGINT,
    course_id BIGINT,
    enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- Payments table
CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_type ENUM('PAYMENT', 'REFUND') NOT NULL,
    payment_status ENUM('PENDING', 'COMPLETED', 'FAILED', 'CANCELLED') NOT NULL,
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    transaction_id VARCHAR(50) UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- Indexes for better performance
CREATE INDEX idx_students_email ON students(email);
CREATE INDEX idx_students_name ON students(last_name, first_name);
CREATE INDEX idx_courses_code ON courses(course_code);
CREATE INDEX idx_payments_student ON payments(student_id);
CREATE INDEX idx_payments_course ON payments(course_id);
CREATE INDEX idx_payments_transaction ON payments(transaction_id);
CREATE INDEX idx_payments_date ON payments(payment_date);

-- Sample data insertion (optional)
INSERT INTO courses (course_code, course_name, description, credits, fee) VALUES
('CS101', 'Java Programming', 'Introduction to Java programming language', 3, 1500.00),
('CS201', 'Spring Framework', 'Advanced Spring Framework development', 4, 2000.00),
('CS301', 'Hibernate ORM', 'Object-Relational Mapping with Hibernate', 3, 1800.00),
('CS401', 'Web Development', 'Full-stack web development', 5, 2500.00);

INSERT INTO students (first_name, last_name, email, phone, date_of_birth, enrollment_date) VALUES
('John', 'Doe', 'john.doe@email.com', '123-456-7890', '1995-05-15', CURDATE()),
('Jane', 'Smith', 'jane.smith@email.com', '098-765-4321', '1996-08-22', CURDATE()),
('Mike', 'Johnson', 'mike.johnson@email.com', '555-123-4567', '1994-12-10', CURDATE()),
('Sarah', 'Williams', 'sarah.williams@email.com', '777-888-9999', '1997-03-08', CURDATE());