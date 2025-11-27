package com.example.app_dev_project.controller;
import com.example.app_dev_project.dtos.*;
import com.example.app_dev_project.services.PlanetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/planets")
public class PlanetController {
    @Autowired
    private PlanetService planetService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<PlanetDTO> createPlanet(@Valid @RequestBody PlanetCreateDTO dto) {
        return new ResponseEntity<>(planetService.createPlanet(dto), HttpStatus.CREATED);
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<PlanetDTO>> getAllPlanets() {
        return ResponseEntity.ok(planetService.getAllPlanets());
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<PlanetDTO> getPlanetById(@PathVariable Integer id) {
        return ResponseEntity.ok(planetService.getPlanetById(id));
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<PlanetDTO> updatePlanet(@PathVariable Integer id, @Valid @RequestBody PlanetCreateDTO dto) {
        return ResponseEntity.ok(planetService.updatePlanet(id, dto));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Void> deletePlanet(@PathVariable Integer id) {
        planetService.deletePlanet(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<PlanetDTO>> getPlanetsByType(@PathVariable String type) {
        return ResponseEntity.ok(planetService.getPlanetsByType(type));
    }
    @GetMapping("/names-and-masses")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<PlanetNameAndMass>> getPlanetNamesAndMasses() {
        return ResponseEntity.ok(planetService.getPlanetNamesAndMasses());
    }
}