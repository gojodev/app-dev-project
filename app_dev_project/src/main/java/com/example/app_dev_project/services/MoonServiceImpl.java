package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.MoonCreateDTO;
import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.MoonRepository;
import com.example.app_dev_project.repositories.PlanetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MoonServiceImpl implements MoonService {

    @Autowired
    private MoonRepository moonRepository;

    @Autowired
    private PlanetRepository planetRepository;

    @Override
    public MoonDTO createMoon(MoonCreateDTO moonCreateDTO) {
        Planet planet = planetRepository.findById(moonCreateDTO.getPlanetId())
                .orElseThrow(() -> new NotFoundException("Planet not found with id: " + moonCreateDTO.getPlanetId()));

        Moon moon = Mappers.toMoonEntity(moonCreateDTO, planet);
        Moon savedMoon = moonRepository.save(moon);
        return Mappers.toMoonDTO(savedMoon);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MoonDTO> getAllMoons() {
        return moonRepository.findAll().stream()
                .map(Mappers::toMoonDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public MoonDTO getMoonById(Integer id) {
        Moon moon = moonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Moon not found with id: " + id));
        return Mappers.toMoonDTO(moon);
    }

    @Override
    public void deleteMoon(Integer id) {
        if (!moonRepository.existsById(id)) {
            throw new NotFoundException("Moon not found with id: " + id);
        }
        moonRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MoonDTO> getMoonsByPlanetName(String planetName) {
        return moonRepository.findByPlanetName(planetName).stream()
                .map(Mappers::toMoonDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Long countMoonsByPlanetId(Integer planetId) {
        return moonRepository.countByPlanetId(planetId);
    }
}

