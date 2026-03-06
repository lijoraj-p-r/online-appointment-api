-- Script to setup the MySQL database for the Appointment Booking API

-- 1. Create the database
CREATE DATABASE IF NOT EXISTS appointment_db;

-- 2. Select the database
USE appointment_db;

-- Optional: Create a specific user for the application (Recommended for production)
-- Replace 'appointment_user' and 'secure_password' with your desired credentials
-- CREATE USER IF NOT EXISTS 'appointment_user'@'localhost' IDENTIFIED BY 'secure_password';
-- GRANT ALL PRIVILEGES ON appointment_db.* TO 'appointment_user'@'localhost';
-- FLUSH PRIVILEGES;
