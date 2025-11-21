package com.example.app_dev_project.controller;

import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.services.MoonService;
import com.example.app_dev_project.services.PlanetService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class RestControls {
    //• Add a new moon to the database, ensuring the planet exists
    //• Retrieve a list of all moons.
    //• Retrieve a moon by its unique ID.
    //• Remove a moon from the database by its unique ID.
    //• List moons by planet name (i.e., retrieve all moons for a specific planet).
    //• Count the number of moons for a specific planet.
    //• Add a new planet to the database.
    //• Retrieve all planets.
    //• Retrieve a planet by its unique ID.
    //• Update the details of an existing planet (e.g., change its mass).
    //• Remove a planet from the database by its unique ID.
    //• Retrieve planets based on their type (e.g., gas giant, terrestrial).
    //• Retrieve specific fields of a planet (e.g., only name and mass_kg for use in other parts of the application).

    private PlanetService planetService;
    private MoonService moonService;

    @GetMapping
    public List<MoonDTO> getMoons() {
        return  moonService.findAll();
    }



}
