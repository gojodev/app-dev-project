CREATE TABLE Planet
(
    planet_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    type VARCHAR(50),
    radius_km DOUBLE,
    mass_kg DOUBLE,
    orbital_period_days DOUBLE
);

CREATE TABLE Moon
(
    moon_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    diameter_km DOUBLE,
    orbital_period_days DOUBLE,
    planet_id INT,
    FOREIGN KEY (planet_id) REFERENCES Planet(planet_id)
);

CREATE TABLE UserAccount
(
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'STAFF', 'STUDENT') NOT NULL,
    enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
