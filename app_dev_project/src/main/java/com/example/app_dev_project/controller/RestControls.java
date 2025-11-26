package com.example.app_dev_project.controller;

import com.example.app_dev_project.entities.Moon;
import com.example.app_dev_project.entities.Planet;
import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.service.MoonService;
import com.example.app_dev_project.service.PlanetService;
import com.example.app_dev_project.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RestControls {

    private final PlanetService planetService;
    private final MoonService moonService;
    private final UserService userService;

    // ========== Planet Endpoints ==========

    @GetMapping("/planets")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<Planet>> getAllPlanets() {
        return ResponseEntity.ok(planetService.getAllPlanets());
    }

    @GetMapping("/planets/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<Planet> getPlanetById(@PathVariable Integer id) {
        return ResponseEntity.ok(planetService.getPlanetById(id));
    }

    @PostMapping("/planets")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Planet> createPlanet(@RequestBody Planet planet) {
        return ResponseEntity.status(HttpStatus.CREATED).body(planetService.createPlanet(planet));
    }

    @PutMapping("/planets/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Planet> updatePlanet(@PathVariable Integer id, @RequestBody Planet planet) {
        return ResponseEntity.ok(planetService.updatePlanet(id, planet));
    }

    @DeleteMapping("/planets/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Void> deletePlanet(@PathVariable Integer id) {
        planetService.deletePlanet(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Moon Endpoints ==========

    @GetMapping("/moons")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<List<Moon>> getAllMoons() {
        return ResponseEntity.ok(moonService.getAllMoons());
    }

    @GetMapping("/moons/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public ResponseEntity<Moon> getMoonById(@PathVariable Integer id) {
        return ResponseEntity.ok(moonService.getMoonById(id));
    }

    @PostMapping("/moons")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Moon> createMoon(@RequestBody Moon moon) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moonService.createMoon(moon));
    }

    @PutMapping("/moons/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Moon> updateMoon(@PathVariable Integer id, @RequestBody Moon moon) {
        return ResponseEntity.ok(moonService.updateMoon(id, moon));
    }

    @DeleteMapping("/moons/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<Void> deleteMoon(@PathVariable Integer id) {
        moonService.deleteMoon(id);
        return ResponseEntity.noContent().build();
    }

    // ========== User Management Endpoints (ADMIN only) ==========

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @PutMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
