package anthony.ai_goyslop.controller;

import anthony.ai_goyslop.entity.Moon;
import anthony.ai_goyslop.service.MoonService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/moons")
public class MoonController {

    private final MoonService moonService;

    public MoonController(MoonService moonService) {
        this.moonService = moonService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public Moon createMoon(@RequestBody Moon moon) {
        return moonService.createMoon(moon);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public List<Moon> getAllMoons() {
        return moonService.getAllMoons();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public Moon getMoonById(@PathVariable Long id) {
        return moonService.getMoonById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public void deleteMoon(@PathVariable Long id) {
        moonService.deleteMoon(id);
    }

    @GetMapping("/planet/{planetName}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public List<Moon> getMoonsByPlanetName(@PathVariable String planetName) {
        return moonService.getMoonsByPlanetName(planetName);
    }

    @GetMapping("/planet/{planetName}/count")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public Long countMoonsByPlanetName(@PathVariable String planetName) {
        return moonService.countMoonsByPlanetName(planetName);
    }
}
