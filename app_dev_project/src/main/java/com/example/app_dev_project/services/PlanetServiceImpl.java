package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.PlanetCreateDTO;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.dtos.PlanetNameAndMass;
import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.PlanetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PlanetServiceImpl implements PlanetService {

    @Autowired
    private PlanetRepository planetRepository;

    @Override
    public PlanetDTO createPlanet(PlanetCreateDTO planetCreateDTO) {
        Planet planet = Mappers.toPlanetEntity(planetCreateDTO);
        Planet savedPlanet = planetRepository.save(planet);
        return Mappers.toPlanetDTO(savedPlanet);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlanetDTO> getAllPlanets() {
        return planetRepository.findAll().stream()
                .map(Mappers::toPlanetDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PlanetDTO getPlanetById(Integer id) {
        Planet planet = planetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Planet not found with id: " + id));
        return Mappers.toPlanetDTO(planet);
    }

    @Override
    public PlanetDTO updatePlanet(Integer id, PlanetCreateDTO planetCreateDTO) {
        Planet planet = planetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Planet not found with id: " + id));

        planet.setName(planetCreateDTO.getName());
        planet.setType(planetCreateDTO.getType());
        planet.setRadiusKm(planetCreateDTO.getRadiusKm());
        planet.setMassKg(planetCreateDTO.getMassKg());
        planet.setOrbitalPeriodDays(planetCreateDTO.getOrbitalPeriodDays());

        Planet updatedPlanet = planetRepository.save(planet);
        return Mappers.toPlanetDTO(updatedPlanet);
    }

    @Override
    public void deletePlanet(Integer id) {
        if (!planetRepository.existsById(id)) {
            throw new NotFoundException("Planet not found with id: " + id);
        }
        planetRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlanetDTO> getPlanetsByType(String type) {
        return planetRepository.findByType(type).stream()
                .map(Mappers::toPlanetDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlanetNameAndMass> getPlanetNamesAndMasses() {
        return planetRepository.findAllNameAndMass();
    }
}

