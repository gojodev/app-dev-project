package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.MoonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class MoonServiceImpl implements MoonService {
    private MoonRepository moonRepository;

    @Override
    public Moon save(Moon moon) {
        return moonRepository.save(moon);
    }

    @Override
    public List<MoonDTO> findAll() {
        return moonRepository
                .findAll()
                .stream()
                .map(Mappers::mapMoonToMoonDTO)
                .toList();
    }

    @Override
    public MoonDTO findById(int id) {
        Moon moon = moonRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("Moon with id " + id + " was not found"));
        return Mappers.mapMoonToMoonDTO(moon);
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
