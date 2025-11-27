package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.PlanetCreateDTO;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.dtos.PlanetNameAndMass;

import java.util.List;

public interface PlanetService {
    PlanetDTO createPlanet(PlanetCreateDTO planetCreateDTO);
    List<PlanetDTO> getAllPlanets();
    PlanetDTO getPlanetById(Integer id);
    PlanetDTO updatePlanet(Integer id, PlanetCreateDTO planetCreateDTO);
    void deletePlanet(Integer id);
    List<PlanetDTO> getPlanetsByType(String type);
    List<PlanetNameAndMass> getPlanetNamesAndMasses();
}

