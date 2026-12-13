-- =====================================================================
-- Grand Nile Hotel Reservation System - Oracle Database 11g XE Script
-- Compatible with CS 207 Lab Sheets (Sheet 6 & Sheet 7)
-- =====================================================================
-- If the 'students' user does not exist yet on Oracle XE, run these
-- two commands first as SYSDBA (cmd: sqlplus / as sysdba):
--   CREATE USER students IDENTIFIED BY 123;
--   GRANT CONNECT, RESOURCE TO students;
-- Then connect as students/123 and run the script below.
-- =====================================================================

-- 1. Staff Users Table (Used in Login & Sign Up scenes)
CREATE TABLE hotel_users (
    user_id NUMBER PRIMARY KEY,
    full_name VARCHAR2(100) NOT NULL,
    username VARCHAR2(50) UNIQUE NOT NULL,
    password VARCHAR2(50) NOT NULL,
    gender VARCHAR2(15) NOT NULL,
    birth_date VARCHAR2(20) NOT NULL
);

-- 2. Hotel Rooms Table (Used in Rooms, Booking, Check-Out & Reports)
CREATE TABLE hotel_rooms (
    room_id NUMBER PRIMARY KEY,
    room_type VARCHAR2(30) NOT NULL,
    price_per_night NUMBER(10, 2) NOT NULL,
    room_status VARCHAR2(20) NOT NULL
);

-- 3. Hotel Guests Table (Used in Guests, Booking & Reports)
CREATE TABLE hotel_guests (
    guest_id NUMBER PRIMARY KEY,
    guest_name VARCHAR2(100) NOT NULL,
    phone VARCHAR2(30) NOT NULL,
    gender VARCHAR2(15) NOT NULL,
    is_vip VARCHAR2(10) NOT NULL
);

-- 4. Reservations Table (Links Guests and Rooms using Foreign Keys)
CREATE TABLE hotel_reservations (
    res_id NUMBER PRIMARY KEY,
    guest_id NUMBER NOT NULL REFERENCES hotel_guests(guest_id),
    room_id NUMBER NOT NULL REFERENCES hotel_rooms(room_id),
    check_in VARCHAR2(20) NOT NULL,
    check_out VARCHAR2(20) NOT NULL,
    nights NUMBER NOT NULL,
    breakfast VARCHAR2(10) NOT NULL,
    total_cost NUMBER(10, 2) NOT NULL,
    res_status VARCHAR2(20) NOT NULL
);

-- =====================================================================
-- Sample Initial Data (Separate INSERT statements for Oracle 11g XE)
-- =====================================================================

INSERT INTO hotel_users VALUES (1, 'Nourhan Ahmed', 'admin', '123', 'Female', '2003-05-14');
INSERT INTO hotel_users VALUES (2, 'Karim Adel', 'staff', '123', 'Male', '2002-11-20');

INSERT INTO hotel_rooms VALUES (101, 'Single', 800, 'Available');
INSERT INTO hotel_rooms VALUES (102, 'Single', 850, 'Occupied');
INSERT INTO hotel_rooms VALUES (201, 'Double', 1400, 'Available');
INSERT INTO hotel_rooms VALUES (202, 'Double', 1450, 'Occupied');
INSERT INTO hotel_rooms VALUES (301, 'Suite', 2600, 'Available');
INSERT INTO hotel_rooms VALUES (302, 'Suite', 2800, 'Available');

INSERT INTO hotel_guests VALUES (1, 'Omar Tarek', '01012345678', 'Male', 'Yes');
INSERT INTO hotel_guests VALUES (2, 'Salma Hassan', '01122334455', 'Female', 'No');
INSERT INTO hotel_guests VALUES (3, 'Youssef Nabil', '01233445566', 'Male', 'No');
INSERT INTO hotel_guests VALUES (4, 'Mariam Sherif', '01544556677', 'Female', 'Yes');

INSERT INTO hotel_reservations VALUES (501, 1, 102, '2026-12-10', '2026-12-13', 3, 'Yes', 2700, 'Active');
INSERT INTO hotel_reservations VALUES (502, 2, 202, '2026-12-11', '2026-12-14', 3, 'No', 4350, 'Active');
INSERT INTO hotel_reservations VALUES (500, 4, 301, '2026-12-01', '2026-12-03', 2, 'Yes', 4950, 'CheckedOut');

COMMIT;
