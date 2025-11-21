package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.PlanetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PlanetServiceImpl implements PlanetService {
    private PlanetRepository planetRepository;

    @Override
    public List<PlanetDTO> findAll() {
        return planetRepository
                .findAll()
                .stream()
                .map(Mappers::mapPlanetToPlanetDTO)
                .toList();
    }

    @Override
    public Optional<PlanetDTO> findById(int id) {
        return planetRepository
                .findPlanetByPlanetId(id)
                .map(Mappers::mapPlanetToPlanetDTO);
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
}
