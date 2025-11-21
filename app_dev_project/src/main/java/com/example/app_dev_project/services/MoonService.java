package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.entities.Moon;

import java.util.List;
import java.util.Optional;

public interface MoonService {
    //• Add a new moon to the database, ensuring the planet exists
    //• Retrieve a list of all moons.
    //• Retrieve a moon by its unique ID.
    //• Remove a moon from the database by its unique ID.
    //• List moons by planet name (i.e., retrieve all moons for a specific planet).
    //• Count the number of moons for a specific planet.


    List<MoonDTO> findAll();
    Optional<MoonDTO> findById(int id);
    void deleteById(int id);
    List<MoonDTO> findAllByPlanetName(String name);
    int countByPlanetName(String planetName);
}
