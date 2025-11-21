package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.PlanetDTO;
import com.example.app_dev_project.repositories.PlanetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PlanetServiceImpl implements PlanetService {
    private PlanetRepository planetRepository;



    @Override
    public void save(PlanetDTO planet) {

    }

    @Override
    public List<PlanetDTO> findAll() {
        return List.of();
    }

    @Override
    public PlanetDTO findOne(Integer id) {
        return null;
    }

    @Override
    public void update(PlanetDTO planet) {

    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public List<PlanetDTO> findByType(String type) {
        return List.of();
    }
}
