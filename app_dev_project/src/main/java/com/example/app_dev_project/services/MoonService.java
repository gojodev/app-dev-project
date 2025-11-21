package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.entities.Moon;

import java.util.List;

public interface MoonService {
    //• Add a new moon to the database, ensuring the planet exists
    //• Retrieve a list of all moons.
    //• Retrieve a moon by its unique ID.
    //• Remove a moon from the database by its unique ID.
    //• List moons by planet name (i.e., retrieve all moons for a specific planet).
    //• Count the number of moons for a specific planet.


    void addMoon(MoonDTO moon);
    List<MoonDTO> findAll();
    MoonDTO findMoonById(Integer id);
    void deleteMoonById(Integer id);
    List<MoonDTO> findAllMoonsByPlanet(String planet);
    int countAllMoonsByPlanet(String planet);


}
