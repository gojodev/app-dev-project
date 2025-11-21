package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.MoonRepository;
import com.example.app_dev_project.repositories.PlanetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class MoonServiceImpl implements MoonService {
    private MoonRepository moonRepository;
    private PlanetRepository planetRepository;

    @Override
    public List<MoonDTO> findAll() {
        return moonRepository
                .findAll()
                .stream()
                .map(Mappers::mapMoonToMoonDTO)
                .toList();
    }

    @Override
    public Optional<MoonDTO> findById(int id) {
        return moonRepository
                .findMoonByMoonId(id)
                .map(Mappers::mapMoonToMoonDTO);
    }

    @Override
    public void deleteById(int id) {
        int deleted = moonRepository.deleteById(id);
        if (deleted == 0) {
            throw new NotFoundException("Moon with id " + id + " was not found");
        }
    }

    @Override
    public List<MoonDTO> findAllByPlanetName(String name) {
        return moonRepository
                .findByPlanet_PlanetNameIgnoreCase(name)
                .stream()
                .map(Mappers::mapMoonToMoonDTO)
                .toList();
    }

    @Override
    public int countByPlanetName(String name) {
        return moonRepository.findByPlanet_PlanetNameIgnoreCase(name).size();
    }


}
