package com.example.app_dev_project.dtos;


import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.entities.Planet;

import java.util.List;

public class Mappers {

    public static MoonDTO mapMoonToMoonDTO(Moon m){
        return new MoonDTO(
                m.getMoonId(),
                m.getMoonName(),
                m.getMoonRadius(),
                m.getMoonOrbitalPeriod(),
                m.getPlanet() != null ?
                new PlanetDTO(
                        m.getPlanet().getPlanetId(),
                        m.getPlanet().getPlanetName(),
                        m.getPlanet().getPlanetType(),
                        m.getPlanet().getPlanetRadius(),
                        m.getPlanet().getPlanetMass(),
                        m.getPlanet().getPlanetOrbitalPeriod(),
                        null
                ) : null
        );
    }


    public static MoonDTO mapMoonToMoonDTONoPlanet(Moon m){
        return new MoonDTO(
                m.getMoonId(),
                m.getMoonName(),
                m.getMoonRadius(),
                m.getMoonOrbitalPeriod(),
                null
        );
    }


    public static PlanetDTO mapPlanetToPlanetDTO(Planet p){
        List<MoonDTO> moonDTOs =
                p.getMoons()
                .stream()
                .map(Mappers::mapMoonToMoonDTONoPlanet)
                .toList();
        return new PlanetDTO(
                p.getPlanetId(),
                p.getPlanetName(),
                p.getPlanetType(),
                p.getPlanetRadius(),
                p.getPlanetMass(),
                p.getPlanetOrbitalPeriod(),
                moonDTOs
        );
    }










}
