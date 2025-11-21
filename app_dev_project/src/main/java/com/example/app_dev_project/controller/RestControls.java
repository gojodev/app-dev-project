package com.example.app_dev_project.controller;

import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.services.MoonService;
import com.example.app_dev_project.services.PlanetService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class RestControls {
    //• Add a new moon to the database, ensuring the planet exists
    //• Retrieve a list of all moons. -                                                     findAllMoons()
    //• Retrieve a moon by its unique ID. -                                                 getMoonById()
    //• Remove a moon from the database by its unique ID. -                                 deleteMoonById()
    //• List moons by planet name (i.e., retrieve all moons for a specific planet).         findAllMoonsByPlanetName()
    //• Count the number of moons for a specific planet.                                    countAllMoonsByPlanetName()
    //• Add a new planet to the database.
    //• Retrieve all planets.                                                               findAllPlanets()
    //• Retrieve a planet by its unique ID.                                                 getPlanetById()
    //• Update the details of an existing planet (e.g., change its mass).
    //• Remove a planet from the database by its unique ID.                                 deletePlanetById()
    //• Retrieve planets based on their type (e.g., gas giant, terrestrial).                findAllPlanetsByType
    //• Retrieve specific fields of a planet

    private MoonService moonService;
    private PlanetService planetService;

    @GetMapping("/moons")
    List<MoonDTO> findAllMoons() {
        return moonService.findAll();
    }

    @GetMapping("/moons/{id}")
    Optional<MoonDTO> getMoonById(@PathVariable int id) {
        return moonService.findById(id);
    }

    @DeleteMapping("/moons/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteMoonById(@PathVariable int id) {
        moonService.deleteById(id);
    }

    @GetMapping("/moons/planet/{planetName}")
    List<MoonDTO> findAllMoonsByPlanetName(@PathVariable String planetName) {
        return moonService.findAllByPlanetName(planetName);
    }

    @GetMapping("/moons/planet/count/{planetName}")
    int countAllMoonsByPlanetName(@PathVariable String planetName) {
        return moonService.countByPlanetName(planetName);
    }

    @GetMapping("/planets")
    List<PlanetDTO> findAllPlanets() {
        return planetService.findAll();
    }

    @GetMapping("/planets/{id}")
    Optional<PlanetDTO> getPlanetById(@PathVariable int id) {
        return planetService.findById(id);
    }

    @DeleteMapping("/planets/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePlanetById(@PathVariable int id) {
        planetService.deleteById(id);
    }

    @GetMapping("/planets/type/{type}")
    List<PlanetDTO> findAllPlanetsByType(@PathVariable String type) {
        return planetService.findByType(type);
    }



}
