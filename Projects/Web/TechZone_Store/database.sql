-- ==========================================================================
-- TechZone Database Schema (database.sql)
-- Requirement 10: Relational Database Integration (MySQL / phpMyAdmin)
-- ==========================================================================

-- 1. Create Database if not exists
CREATE DATABASE IF NOT EXISTS techzone_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE techzone_db;

-- 2. Create Table for Contact & Hardware Inquiries
CREATE TABLE IF NOT EXISTS contact_messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    student_id VARCHAR(50) DEFAULT 'N/A',
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(25) NOT NULL,
    hardware_interest VARCHAR(100) DEFAULT 'General',
    inquiry_type VARCHAR(50) DEFAULT 'General',
    message TEXT NOT NULL,
    submission_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Pre-populated Sample Data for Instant Viva Demonstration
INSERT INTO contact_messages (full_name, student_id, email, phone, hardware_interest, inquiry_type, message) VALUES
('Amr Youssef', '20240188', 'amr.youssef@sci.asu.edu.eg', '01011223344', 'TechZone Pro 16', 'New Purchase', 'Inquiring about student installment discount for Faculty of Science Batch 84.'),
('Sara Mohamed', '20240215', 'sara.mohamed@sci.asu.edu.eg', '01122334455', 'TechZone Air 14', 'Lab Support', 'Requesting confirmation of NetBeans 8.2 and MySQL pre-installation support.'),
('Khaled Mahmoud', '20240320', 'khaled.m@sci.asu.edu.eg', '01233445566', 'Developer Accessories', 'Warranty Service', 'Inquiring about 2-year warranty replacement terms on the developer headset.');
