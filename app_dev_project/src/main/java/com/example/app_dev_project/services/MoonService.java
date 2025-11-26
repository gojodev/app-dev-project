package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.entities.Moon;

import java.util.List;

public interface MoonService {
    Moon save(Moon moon);
    List<MoonDTO> findAll();
    MoonDTO findById(int id);
    void deleteById(int id);
    List<MoonDTO> findAllByPlanetName(String name);
    int countByPlanetName(String planetName);
}
