package com.example.app_dev_project.service;

import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repository.MoonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MoonService {
    
    private final MoonRepository moonRepository;
    
    public List<Moon> getAllMoons() {
        return moonRepository.findAll();
    }
    
    public Moon getMoonById(Integer id) {
        return moonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Moon not found with id: " + id));
    }
    
    public Moon createMoon(Moon moon) {
        return moonRepository.save(moon);
    }
    
    public Moon updateMoon(Integer id, Moon moon) {
        Moon existingMoon = getMoonById(id);
        existingMoon.setMoonName(moon.getMoonName());
        existingMoon.setMoonDiameter(moon.getMoonDiameter());
        existingMoon.setMoonOrbitalPeriod(moon.getMoonOrbitalPeriod());
        existingMoon.setPlanet(moon.getPlanet());
        return moonRepository.save(existingMoon);
    }
    
    public void deleteMoon(Integer id) {
        Moon moon = getMoonById(id);
        moonRepository.delete(moon);
    }
}

