-- Insert Planets
INSERT INTO Planet (name, type, radius_km, mass_kg, orbital_period_days)
VALUES
    ('Mercury', 'Terrestrial', 2439.7, 3.3011e23, 88),
    ('Venus', 'Terrestrial', 6051.8, 4.8675e24, 225),
    ('Earth', 'Terrestrial', 6371, 5.97237e24, 365),
    ('Mars', 'Terrestrial', 3389.5, 6.4171e23, 687),
    ('Jupiter', 'Gas Giant', 69911, 1.8982e27, 4333),
    ('Saturn', 'Gas Giant', 58232, 5.6834e26, 10759),
    ('Uranus', 'Ice Giant', 25362, 8.6810e25, 30687),
    ('Neptune', 'Ice Giant', 24622, 1.02413e26, 60190);

-- Insert Moons
INSERT INTO Moon (name, diameter_km, orbital_period_days, planet_id)
VALUES
    ('Moon', 3474.8, 27.3, 3),            -- Earth's moon
    ('Phobos', 22.4, 0.3, 4),             -- Mars
    ('Deimos', 12.4, 1.3, 4),
    ('Io', 3643.2, 1.8, 5),               -- Jupiter
    ('Europa', 3121.6, 3.5, 5),
    ('Ganymede', 5268.2, 7.1, 5),
    ('Callisto', 4820.6, 16.7, 5),
    ('Titan', 5149.5, 15.9, 6),           -- Saturn
    ('Enceladus', 504.2, 1.4, 6),
    ('Triton', 2706.8, -5.9, 8);          -- Neptune

-- Insert Users
INSERT INTO UserAccount (username, password, role, enabled)
VALUES
    ('admin_user', 'hashed_password_123', 'ADMIN', TRUE),
    ('john_doe', 'hashed_password_abc', 'STAFF', TRUE),
    ('student123', 'hashed_password_xyz', 'STUDENT', TRUE);
