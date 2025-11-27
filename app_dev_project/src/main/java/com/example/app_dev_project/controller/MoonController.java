package com.example.app_dev_project.controller;
import com.example.app_dev_project.dtos.*;
import com.example.app_dev_project.services.MoonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/moons")
public class MoonController {
    @Autowired
    private MoonService moonService;
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<MoonDTO> createMoon(@Valid @RequestBody MoonCreateDTO dto) {
        return new ResponseEntity<>(moonService.createMoon(dto), HttpStatus.CREATED);
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<MoonDTO>> getAllMoons() {
        return ResponseEntity.ok(moonService.getAllMoons());
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<MoonDTO> getMoonById(@PathVariable Integer id) {
        return ResponseEntity.ok(moonService.getMoonById(id));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Void> deleteMoon(@PathVariable Integer id) {
        moonService.deleteMoon(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/planet/{planetName}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<MoonDTO>> getMoonsByPlanetName(@PathVariable String planetName) {
        return ResponseEntity.ok(moonService.getMoonsByPlanetName(planetName));
    }
    @GetMapping("/count/planet/{planetId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<Long> countMoonsByPlanetId(@PathVariable Integer planetId) {
        return ResponseEntity.ok(moonService.countMoonsByPlanetId(planetId));
    }
}