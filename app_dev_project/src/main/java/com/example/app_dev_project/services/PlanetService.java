package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.PlanetDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface PlanetService {
    //• Add a new planet to the database.
    //• Retrieve all planets.
    //• Retrieve a planet by its unique ID.
    //• Update the details of an existing planet (e.g., change its mass).
    //• Remove a planet from the database by its unique ID.
    //• Retrieve planets based on their type (e.g., gas giant, terrestrial).
    //• Retrieve specific fields of a planet (e.g., only name and mass_kg for use in other parts of the application).

    List<PlanetDTO> findAll();
    Optional<PlanetDTO> findById(int id);
    void deleteById(int id);
    List<PlanetDTO> findByType(String type);
}
