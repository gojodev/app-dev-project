package com.example.app_dev_project.dtos;


import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.entities.User;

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

    public static Moon mapMoonCreateDTOtoMoon(MoonCreateDTO m, Planet planet){
        return new Moon(
                0,
                m.name(),
                m.radius(),
                m.orbitalPeriod(),
                planet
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

    public static PlanetDTO mapPlanetToPlanetDTONoPlanet(Planet p){
        return new PlanetDTO(
                p.getPlanetId(),
                p.getPlanetName(),
                p.getPlanetType(),
                p.getPlanetRadius(),
                p.getPlanetMass(),
                p.getPlanetOrbitalPeriod(),
                null
        );
    }

    public static Planet mapPlanetDtoToPlanet(PlanetDTO p){
        return new Planet(
                p.planetId(),
                p.name(),
                p.type(),
                p.radius(),
                p.mass(),
                p.orbitalPeriod(),
                null
        );
    }

    public static Planet mapPlanetCreateDtoToPlanet(PlanetCreateDTO p) {
        return new Planet(
                0,
                p.name(),
                p.type(),
                p.radius(),
                p.mass(),
                p.orbitalPeriod(),
                null
        );
    }

    public static PlanetNameAndMass mapPlanetToPlanetNameAndMassDTO(Planet p){
        return new PlanetNameAndMass(
                p.getPlanetName(),
                p.getPlanetMass()
        );
    }

    public static UserDTO mapUserToUserDTO(User u){
        return new UserDTO(
                u.getUsername(),
                u.getPassword(),
                u.getRole(),
                u.isEnabled()
        );
    }


    public static User mapUserDtoToUser(UserDTO u) {
        return new User(
                0L,
                u.username(),
                u.password(),
                u.role(),
                u.enabled()
        );
    }
}
