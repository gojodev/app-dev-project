INSERT INTO planets (planet_name, planet_type, planet_radius, planet_mass, planet_orbital_period)
VALUES
    ('Earth', 'Terrestrial', 6371, 5972, 365),
    ('Mars', 'Terrestrial', 3390, 641, 687),
    ('Jupiter', 'Gas Giant', 69911, 1898000, 4333);

INSERT INTO moons (moon_name, moon_radius, moon_orbital_period, planet_id) -- Earth
VALUES
    ('Moon', 1474, 27, 1);

INSERT INTO moons (moon_name, moon_radius, moon_orbital_period, planet_id) -- Mars
VALUES
    ('Phobos', 22, 0, 2),
    ('Deimos', 12, 1, 2);

INSERT INTO moons (moon_name, moon_radius, moon_orbital_period, planet_id) -- Jupiter
VALUES
    ('Io', 1643, 2, 3),
    ('Europa', 1122, 4, 3),
    ('Ganymede', 2268, 7, 3),
    ('Callisto', 2821, 17, 3),
    ('Amalthea', 150, 0, 3);
