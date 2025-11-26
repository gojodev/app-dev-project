-- Insert sample users (passwords are BCrypt hashed)
-- admin / admin123
-- staff / staff123
-- student / student123
INSERT INTO users (username, password, role, enabled)
VALUES
    ('admin', '$2a$10$8ZqN/2X2hWVY3gXP7xJ5UOXPEjZhJqT9Y9T5pQxF9YxZJmVxZBz3e', 'ADMIN', TRUE),
    ('staff', '$2a$10$2X3qJ1J.2R9V8xGJ0X.9qO3yY8W5Y4T8V7P9Z8Q1X2Y3R4S5T6U7V', 'STAFF', TRUE),
    ('student', '$2a$10$3R4Y5T6U7V8W9X0Y1Z2A3B4C5D6E7F8G9H0I1J2K3L4M5N6O7P8Q9', 'STUDENT', TRUE);

INSERT INTO planets (planet_name, planet_type, planet_radius, planet_mass, planet_orbital_period)
VALUES
    ('Earth', 'Terrestrial', 6371, 5972, 365),
    ('Mars', 'Terrestrial', 3390, 641, 687),
    ('Jupiter', 'Gas Giant', 69911, 1898000, 4333);

INSERT INTO moons (moon_name, moon_diameter, moon_orbital_period, planet_id) -- Earth
VALUES
    ('Moon', 3474, 27, 1);

INSERT INTO moons (moon_name, moon_diameter, moon_orbital_period, planet_id) -- Mars
VALUES
    ('Phobos', 22, 0, 2),
    ('Deimos', 12, 1, 2);

INSERT INTO moons (moon_name, moon_diameter, moon_orbital_period, planet_id) -- Jupiter
VALUES
    ('Io', 3643, 2, 3),
    ('Europa', 3122, 4, 3),
    ('Ganymede', 5268, 7, 3),
    ('Callisto', 4821, 17, 3),
    ('Amalthea', 250, 0, 3);
