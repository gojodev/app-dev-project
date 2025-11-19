CREATE TABLE planets (
                         planet_id INT PRIMARY KEY AUTO_INCREMENT,
                         planet_name VARCHAR(50) UNIQUE NOT NULL,
                         planet_type VARCHAR(50),
                         planet_radius INT,
                         planet_mass INT,
                         planet_orbital_period INT
);

CREATE TABLE moons (
                       moon_id INT PRIMARY KEY AUTO_INCREMENT,
                       moon_name VARCHAR(50) UNIQUE NOT NULL,
                       moon_diameter INT,
                       moon_orbital_period INT,
                       planet_id INT,
                       CONSTRAINT fk_planet FOREIGN KEY (planet_id)
                               REFERENCES planets(planet_id)
                               ON DELETE SET NULL
                               ON UPDATE CASCADE
);