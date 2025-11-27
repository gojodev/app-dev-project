package com.example.app_dev_project.dtos;

import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.entities.Planet;

import java.util.List;
import java.util.stream.Collectors;

public class Mappers {

    public static PlanetDTO toPlanetDTO(Planet planet) {
        PlanetDTO dto = new PlanetDTO();
        dto.setPlanetId(planet.getPlanetId());
        dto.setName(planet.getName());
        dto.setType(planet.getType());
        dto.setRadiusKm(planet.getRadiusKm());
        dto.setMassKg(planet.getMassKg());
        dto.setOrbitalPeriodDays(planet.getOrbitalPeriodDays());
        if (planet.getMoons() != null) {
            dto.setMoons(planet.getMoons().stream()
                    .map(Mappers::toMoonDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public static Planet toPlanetEntity(PlanetCreateDTO dto) {
        Planet planet = new Planet();
        planet.setName(dto.getName());
        planet.setType(dto.getType());
        planet.setRadiusKm(dto.getRadiusKm());
        planet.setMassKg(dto.getMassKg());
        planet.setOrbitalPeriodDays(dto.getOrbitalPeriodDays());
        return planet;
    }

    public static MoonDTO toMoonDTO(Moon moon) {
        MoonDTO dto = new MoonDTO();
        dto.setMoonId(moon.getMoonId());
        dto.setName(moon.getName());
        dto.setDiameterKm(moon.getDiameterKm());
        dto.setOrbitalPeriodDays(moon.getOrbitalPeriodDays());
        if (moon.getPlanet() != null) {
            dto.setPlanetId(moon.getPlanet().getPlanetId());
            dto.setPlanetName(moon.getPlanet().getName());
        }
        return dto;
    }

    public static Moon toMoonEntity(MoonCreateDTO dto, Planet planet) {
        Moon moon = new Moon();
        moon.setName(dto.getName());
        moon.setDiameterKm(dto.getDiameterKm());
        moon.setOrbitalPeriodDays(dto.getOrbitalPeriodDays());
        moon.setPlanet(planet);
        return moon;
    }
}

