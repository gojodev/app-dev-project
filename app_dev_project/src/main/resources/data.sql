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
