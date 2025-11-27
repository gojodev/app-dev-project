package com.example.app_dev_project.controller;

import com.example.app_dev_project.dtos.*;
import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.services.MoonService;
import com.example.app_dev_project.services.PlanetService;
import com.example.app_dev_project.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class RestControls {
        private MoonService moonService;
        private PlanetService planetService;
        private UserService userService;

        @PostMapping("/moons/create")
        @ResponseStatus(HttpStatus.CREATED)
        MoonDTO createMoon( @RequestBody MoonCreateDTO moonDTO){
            PlanetDTO planetDTO = planetService.findById(moonDTO.planetId());
            Planet planet = Mappers.mapPlanetDtoToPlanet(planetDTO);
            Moon newMoon = Mappers.mapMoonCreateDTOtoMoon(moonDTO,planet);
            newMoon = moonService.save(newMoon);
            return Mappers.mapMoonToMoonDTO(newMoon);
        }

        @GetMapping("/moons")
        List<MoonDTO> findAllMoons() {
            return moonService.findAll();
        }

        @GetMapping("/moons/{id}")
        MoonDTO getMoonById(@PathVariable int id) {
            return moonService.findById(id);
        }

        @DeleteMapping("/moons/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        void deleteMoonById(@PathVariable int id) {
            moonService.deleteById(id);
        }

        @GetMapping("/moons/planet/{planetName}")
        List<MoonDTO> findAllMoonsByPlanetName(@PathVariable String planetName) {
            return moonService.findAllByPlanetName(planetName);
        }

        @PreAuthorize("hasAnyRole('STUDENT', 'STAFF', 'ADMIN')")
        @GetMapping("/moons/planet/count/{planetName}")
        int countAllMoonsByPlanetName(@PathVariable String planetName) {
            return moonService.countByPlanetName(planetName);
        }

        @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
        @PostMapping("planets/create")
        @ResponseStatus(HttpStatus.CREATED)
        PlanetDTO createPlanet(@Valid @RequestBody PlanetCreateDTO planetCreateDTO) {
            Planet newPlanet = Mappers.mapPlanetCreateDtoToPlanet(planetCreateDTO);
            newPlanet = planetService.save(newPlanet);
            return Mappers.mapPlanetToPlanetDTONoPlanet(newPlanet);
        }

        @PreAuthorize("hasAnyRole('STUDENT', 'STAFF', 'ADMIN')")
        @GetMapping("/planets")
        List<PlanetDTO> findAllPlanets() {
            return planetService.findAll();
        }

        @PreAuthorize("hasAnyRole('STUDENT', 'STAFF', 'ADMIN')")
        @GetMapping("/planets/{id}")
        PlanetDTO getPlanetById(@PathVariable int id) {
            return planetService.findById(id);
        }

        @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
        @PatchMapping("/planets/update/{id}/{radius}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        void updatePlanetRadiusById(@PathVariable int id, @PathVariable int radius) {
            planetService.updateRadius(id, radius);
        }

        @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
        @DeleteMapping("/planets/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        void deletePlanetById(@PathVariable int id) {
            planetService.deleteById(id);
        }

        @PreAuthorize("hasAnyRole('STUDENT', 'STAFF', 'ADMIN')")
        @GetMapping("/planets/type/{type}")
        List<PlanetDTO> findAllPlanetsByType(@PathVariable String type) {
            return planetService.findByType(type);
        }

        @PreAuthorize("hasAnyRole('STUDENT', 'STAFF', 'ADMIN')")
        @GetMapping("/planets/fields/{id}")
        PlanetNameAndMass findPlanetNameAndMassById(@PathVariable int id) {
            return planetService.findNameAndMassById(id);
        }

        @QueryMapping
        UserDTO findUserById(@Argument long id) {
            return userService.findById(id);
        }

        @MutationMapping
        UserDTO saveUser(@Valid @Argument("user") UserDTO userDTO) {
            User user = Mappers.mapUserDtoToUser(userDTO);
            user = userService.save(user);
            return Mappers.mapUserToUserDTO(user);
        }



}
