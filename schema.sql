-- Hospital Management System SQL schema (MySQL)
DROP DATABASE IF EXISTS hospital_db;
CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE admin (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL
);

CREATE TABLE doctor (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  specialization VARCHAR(100) NOT NULL,
  phone VARCHAR(20),
  email VARCHAR(100)
);

CREATE TABLE patient (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  age INT,
  gender VARCHAR(10),
  phone VARCHAR(20),
  email VARCHAR(100)
);

CREATE TABLE appointment (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  appointment_date DATE NOT NULL,
  appointment_time TIME NOT NULL,
  remarks VARCHAR(255),
  FOREIGN KEY (patient_id) REFERENCES patient(id) ON DELETE CASCADE,
  FOREIGN KEY (doctor_id) REFERENCES doctor(id) ON DELETE CASCADE
);

-- Insert a default admin (username: admin, password: admin123)
INSERT INTO admin (username, password) VALUES ('admin', 'admin123');

-- Sample doctors
INSERT INTO doctor (name, specialization, phone, email) VALUES
('Dr. Asha Kumar', 'Cardiology', '9876543210', 'asha@example.com'),
('Dr. Rohit Sharma', 'Orthopedics', '9123456780', 'rohit@example.com');

-- Sample patients
INSERT INTO patient (name, age, gender, phone, email) VALUES
('Rahul Verma', 30, 'Male', '9000000001', 'rahul@example.com'),
('Sneha Gupta', 25, 'Female', '9000000002', 'sneha@example.com');

-- Sample appointment
INSERT INTO appointment (patient_id, doctor_id, appointment_date, appointment_time, remarks)
VALUES (1, 1, CURDATE(), '10:30:00', 'Initial consultation');
