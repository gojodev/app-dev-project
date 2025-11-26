package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.dtos.PlanetNameAndMass;
import com.example.app_dev_project.entities.Planet;
import java.util.List;


public interface PlanetService {
    Planet save(Planet planet);
    List<PlanetDTO> findAll();
    PlanetDTO findById(int id);
    void updateRadius(int id, int radius);
    void deleteById(int id);
    List<PlanetDTO> findByType(String type);
    PlanetNameAndMass findNameAndMassById(int id);
}
