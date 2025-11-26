package com.example.app_dev_project.service;

import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repository.PlanetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanetService {
    
    private final PlanetRepository planetRepository;
    
    public List<Planet> getAllPlanets() {
        return planetRepository.findAll();
    }
    
    public Planet getPlanetById(Integer id) {
        return planetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Planet not found with id: " + id));
    }
    
    public Planet createPlanet(Planet planet) {
        return planetRepository.save(planet);
    }
    
    public Planet updatePlanet(Integer id, Planet planet) {
        Planet existingPlanet = getPlanetById(id);
        existingPlanet.setPlanetName(planet.getPlanetName());
        existingPlanet.setPlanetType(planet.getPlanetType());
        existingPlanet.setPlanetRadius(planet.getPlanetRadius());
        existingPlanet.setPlanetMass(planet.getPlanetMass());
        existingPlanet.setPlanetOrbitalPeriod(planet.getPlanetOrbitalPeriod());
        return planetRepository.save(existingPlanet);
    }
    
    public void deletePlanet(Integer id) {
        Planet planet = getPlanetById(id);
        planetRepository.delete(planet);
    }
}

