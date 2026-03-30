-- Create database and tables for Activity Point Management
CREATE DATABASE IF NOT EXISTS activitypoint CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE activitypoint;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(180) NOT NULL,
  email VARCHAR(180) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role ENUM('student','advisor') NOT NULL,
  enrollmentId VARCHAR(100) DEFAULT NULL,
  department VARCHAR(150) DEFAULT NULL,
  createdAt DATETIME NOT NULL,
  updatedAt DATETIME NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS activities (
  id INT AUTO_INCREMENT PRIMARY KEY,
  studentId INT NOT NULL,
  title VARCHAR(255) NOT NULL,
  `group` TINYINT NOT NULL,
  category VARCHAR(150) NOT NULL,
  `level` TINYINT NOT NULL,
  participationType VARCHAR(50) NOT NULL,
  eventType VARCHAR(50) NOT NULL,
  points INT NOT NULL,
  certificatePath VARCHAR(255) DEFAULT NULL,
  status ENUM('Pending','Approved','Rejected') NOT NULL DEFAULT 'Pending',
  rejectionReason VARCHAR(255) DEFAULT NULL,
  eventDate DATETIME DEFAULT NULL,
  createdAt DATETIME NOT NULL,
  updatedAt DATETIME NOT NULL,
  FOREIGN KEY (studentId) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS api_tokens (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  token VARCHAR(128) NOT NULL UNIQUE,
  expires_at DATETIME NOT NULL,
  created_at DATETIME NOT NULL,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO users (name, email, password, role, enrollmentId, department, createdAt, updatedAt)
VALUES
('Advisor User', 'advisor@example.com', 'password', 'advisor', NULL, 'Computer Science', NOW(), NOW()),
('Student One', 'student1@example.com', 'password', 'student', 'STU001', NULL, NOW(), NOW()),
('Student Two', 'student2@example.com', 'password', 'student', 'STU002', NULL, NOW(), NOW()),
('Student Three', 'student3@example.com', 'password', 'student', 'STU003', NULL, NOW(), NOW());

INSERT INTO activities (studentId, title, `group`, category, `level`, participationType, eventType, points, certificatePath, status, rejectionReason, eventDate, createdAt, updatedAt)
VALUES
(2, 'College Coding Contest', 1, 'Coding', 1, 'Participated', 'Individual', 1, NULL, 'Approved', NULL, NOW(), NOW(), NOW()),
(2, 'State Science Fair', 1, 'Science', 3, 'Winner', 'Group', 10, NULL, 'Approved', NULL, NOW(), NOW(), NOW()),
(2, 'National Tech Meet', 2, 'Presentation', 4, 'Participated', 'Individual', 20, NULL, 'Pending', NULL, NOW(), NOW(), NOW()),
(3, 'International Workshop', 3, 'Workshop', 5, 'Participated', 'Group', 40, NULL, 'Approved', NULL, NOW(), NOW(), NOW());
