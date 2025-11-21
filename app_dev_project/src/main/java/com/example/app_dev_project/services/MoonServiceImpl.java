package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.MoonDTO;
import com.example.app_dev_project.repositories.MoonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MoonServiceImpl implements MoonService {
    private MoonRepository moonRepository;

    public void addMoon(MoonDTO moon) {

    }

    public List<MoonDTO> findAll() {
        return moonRepository
                .findAll()
                .stream()
                .map(Mappers::mapMoonToMoonDTO)
                .toList();
    }

    public MoonDTO findMoonById(Integer id) {
        return null;
    }

    public void deleteMoonById(Integer id) {

    }

    public List<MoonDTO> findAllMoonsByPlanet(String planet) {
        return List.of();
    }

    public int countAllMoonsByPlanet(String planet) {
        return 0;
    }
}
