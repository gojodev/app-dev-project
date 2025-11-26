package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.dtos.PlanetNameAndMass;
import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.PlanetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class PlanetServiceImpl implements PlanetService {
    private PlanetRepository planetRepository;

    @Override
    public Planet save(Planet planet) {
        return planetRepository.save(planet);
    }

    @Override
    public List<PlanetDTO> findAll() {
        return planetRepository
                .findAll()
                .stream()
                .map(Mappers::mapPlanetToPlanetDTO)
                .toList();
    }

    @Override
    public PlanetDTO findById(int id) {
        Planet planet = planetRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("Planet with id " + id + " was not found"));
        return Mappers.mapPlanetToPlanetDTO(planet);
    }

    @Override
    public void updateRadius(int id, int radius) {
        Planet planet = planetRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("Planet with id " + id + " was not found"));
        planet.setPlanetRadius(radius);
        planetRepository.save(planet);
    }

    @Override
    public void deleteById(int id) {
        int deleted = planetRepository.deleteById(id);
        if (deleted == 0) {
            throw new NotFoundException("Planet with id " + id + " was not found");
        }
    }

    @Override
    public List<PlanetDTO> findByType(String type) {
        return planetRepository
                .findAllByPlanetTypeIgnoreCase(type)
                .stream()
                .map(Mappers::mapPlanetToPlanetDTO)
                .toList();
    }

    @Override
    public PlanetNameAndMass findNameAndMassById(int id) {
        return planetRepository
                .findById(id)
                .map(Mappers::mapPlanetToPlanetNameAndMassDTO)
                .orElseThrow(() -> new NotFoundException("Planet with id " + id + " was not found"));
    }
}
