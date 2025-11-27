-- Insert sample users (passwords are BCrypt hashed)
-- admin / admin123
-- staff / staff123
-- student / student123
INSERT INTO users (username, password, role, enabled)
VALUES
    ('admin', '$2a$10$BMi0QQHZZEeZU9huSBgde.iiLHvItHdTByJcSH6Fp3c1F7RxqCXky', 'ADMIN', TRUE),
    ('staff', '$2a$10$GxEa9Z.m0PtgU7vEYtWEquTEMJs2ZRGyvWPLAGR.Mpdxv7UNJ4LPi', 'STAFF', TRUE),
    ('student', '$2a$10$R30sKM/6jJmjriHWerr2qewmjzNdAzoSzPvw.iQfrcIfnljp52a2S', 'STUDENT', TRUE);

INSERT INTO planets (planet_name, planet_type, planet_radius, planet_mass, planet_orbital_period)
VALUES
    ('Earth', 'Terrestrial', 6371, 5972, 365),
    ('Mars', 'Terrestrial', 3390, 641, 687),
    ('Jupiter', 'Gas Giant', 69911, 1898000, 4333);

INSERT INTO moons (moon_name, moon_radius, moon_orbital_period, planet_id)
VALUES
    ('Moon', 1737, 27, 1),
    ('Phobos', 11, 0, 2),
    ('Deimos', 6, 1, 2),
    ('Io', 1821, 2, 3),
    ('Europa', 1560, 4, 3),
    ('Ganymede', 2634, 7, 3),
    ('Callisto', 2410, 17, 3);

