CREATE DATABASE railway_reservation_system;

USE railway_reservation_system;

-- USERS TABLE

CREATE TABLE users (
id INT PRIMARY KEY AUTO_INCREMENT,
full_name VARCHAR(100),
username VARCHAR(50) UNIQUE,
email VARCHAR(100),
phone VARCHAR(15),
password VARCHAR(100)
);

-- TRAINS TABLE

CREATE TABLE trains (
train_no VARCHAR(20) PRIMARY KEY,
train_name VARCHAR(100),
source_station VARCHAR(100),
destination_station VARCHAR(100),
departure_time VARCHAR(20),
arrival_time VARCHAR(20),
seats_left INT
);

-- RESERVATIONS TABLE

CREATE TABLE reservations (
reservation_id INT PRIMARY KEY AUTO_INCREMENT,
pnr_number VARCHAR(50),
username VARCHAR(50),
passenger_name VARCHAR(100),
age INT,
train_number VARCHAR(20),
source_station VARCHAR(100),
destination_station VARCHAR(100),
class_type VARCHAR(20),
journey_date DATE,
seat_number VARCHAR(20),
status VARCHAR(20)
);

-- SAMPLE TRAIN DATA

INSERT INTO trains VALUES
('12727', 'Godavari Express', 'Hyderabad', 'Bangalore', '06:00 AM', '06:30 PM', 120),

('12615', 'GT Express', 'Hyderabad', 'Bangalore', '09:00 AM', '10:00 PM', 100),

('17210', 'Bangalore Express', 'Hyderabad', 'Bangalore', '11:00 AM', '01:00 AM', 150),

('12841', 'Coromandel Express', 'Hyderabad', 'Chennai', '07:00 AM', '07:30 PM', 80),

('12604', 'Chennai Mail', 'Hyderabad', 'Chennai', '10:00 AM', '11:00 PM', 95),

('16032', 'Andhra Express', 'Hyderabad', 'Chennai', '01:00 PM', '02:00 AM', 60),

('18046', 'East Coast Express', 'Hyderabad', 'Kolkata', '05:00 AM', '06:00 AM', 60),

('12864', 'Howrah Express', 'Hyderabad', 'Kolkata', '08:00 AM', '10:00 AM', 75),

('12028', 'Shatabdi Express', 'Bangalore', 'Chennai', '06:00 AM', '11:00 AM', 85),

('12608', 'Lalbagh Express', 'Bangalore', 'Chennai', '09:00 AM', '03:00 PM', 99),

('16521', 'Kaveri Express', 'Bangalore', 'Chennai', '01:00 PM', '08:00 PM', 100),

('18464', 'Prashanti Express', 'Bangalore', 'Visakhapatnam', '05:30 AM', '10:00 PM', 110),

('18568', 'Vizag Express', 'Bangalore', 'Visakhapatnam', '09:00 AM', '01:00 AM', 140),

('12840', 'Mail Express', 'Chennai', 'Kolkata', '04:00 AM', '09:00 PM', 90),

('12666', 'Howrah Mail', 'Chennai', 'Kolkata', '07:00 AM', '11:00 PM', 85),

('12740', 'Simhadri Express', 'Visakhapatnam', 'Hyderabad', '06:00 AM', '03:00 PM', 70),

('17015', 'Visakha Express', 'Visakhapatnam', 'Hyderabad', '10:00 AM', '08:00 PM', 65);
