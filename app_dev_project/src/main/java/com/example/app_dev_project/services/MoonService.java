package com.example.app_dev_project.services;
import com.example.app_dev_project.dtos.MoonCreateDTO;
import com.example.app_dev_project.dtos.MoonDTO;
import java.util.List;
public interface MoonService {
    MoonDTO createMoon(MoonCreateDTO moonCreateDTO);
    List<MoonDTO> getAllMoons();
    MoonDTO getMoonById(Integer id);
    void deleteMoon(Integer id);
    List<MoonDTO> getMoonsByPlanetName(String planetName);
    Long countMoonsByPlanetId(Integer planetId);
}