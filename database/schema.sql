
-- Airline Management System Database Schema
-- Compatible with H2 Database

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS flights;
DROP TABLE IF EXISTS passengers;
DROP TABLE IF EXISTS airlines;

-- Airlines table
CREATE TABLE airlines (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(10) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Passengers table
CREATE TABLE passengers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    passport_number VARCHAR(20) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Flights table
CREATE TABLE flights (
    id INT PRIMARY KEY AUTO_INCREMENT,
    flight_number VARCHAR(20) NOT NULL UNIQUE,
    airline_id INT NOT NULL,
    origin VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    departure_time TIMESTAMP NOT NULL,
    arrival_time TIMESTAMP NOT NULL,
    capacity INT NOT NULL CHECK (capacity > 0),
    price DECIMAL(10, 2) NOT NULL CHECK (price >= 0),
    available_seats INT NOT NULL,
    status VARCHAR(20) DEFAULT 'SCHEDULED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (airline_id) REFERENCES airlines(id) ON DELETE CASCADE
);

-- Create Bookings table
CREATE TABLE bookings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_id INT NOT NULL,
    flight_id INT NOT NULL,
    booking_date DATE NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'CONFIRMED',
    seat_number VARCHAR(10),
    total_price DECIMAL(10, 2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (passenger_id) REFERENCES passengers(id) ON DELETE CASCADE,
    FOREIGN KEY (flight_id) REFERENCES flights(id) ON DELETE CASCADE
);

-- Insert sample data
INSERT INTO airlines (name, code) VALUES
('Sky Airlines', 'SKY'),
('Blue Wings', 'BWG'),
('Air Express', 'AEX'),
('Global Airways', 'GAW'),
('Swift Air', 'SWF');

INSERT INTO passengers (name, email, phone, passport_number) VALUES
('John Doe', 'john.doe@email.com', '+1-555-0123', 'P123456789'),
('Jane Smith', 'jane.smith@email.com', '+1-555-0456', 'P987654321'),
('Mike Johnson', 'mike.johnson@email.com', '+1-555-0789', 'P456789123'),
('Sarah Wilson', 'sarah.wilson@email.com', '+1-555-0321', 'P789123456'),
('David Brown', 'david.brown@email.com', '+1-555-0654', 'P321654987');

INSERT INTO flights (flight_number, airline_id, origin, destination, departure_time, arrival_time, capacity, price, available_seats) VALUES
('SKY101', 1, 'New York', 'Los Angeles', '2024-02-15 08:00:00', '2024-02-15 11:30:00', 180, 299.99, 180),
('BWG202', 2, 'Chicago', 'Miami', '2024-02-16 14:30:00', '2024-02-16 18:45:00', 150, 249.99, 150),
('AEX303', 3, 'Boston', 'Seattle', '2024-02-17 09:15:00', '2024-02-17 12:45:00', 200, 349.99, 200),
('GAW404', 4, 'Dallas', 'Denver', '2024-02-18 16:20:00', '2024-02-18 18:30:00', 120, 199.99, 120),
('SWF505', 5, 'Phoenix', 'Portland', '2024-02-19 11:45:00', '2024-02-19 14:15:00', 160, 279.99, 160);

INSERT INTO bookings (passenger_id, flight_id, booking_date, status, total_price) VALUES
(1, 1, '2024-02-10', 'CONFIRMED', 299.99),
(2, 2, '2024-02-11', 'CONFIRMED', 249.99),
(3, 3, '2024-02-12', 'CONFIRMED', 349.99),
(1, 4, '2024-02-13', 'CONFIRMED', 199.99),
(4, 5, '2024-02-14', 'CONFIRMED', 279.99);

