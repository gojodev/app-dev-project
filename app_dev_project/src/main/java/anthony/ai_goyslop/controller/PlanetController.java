package anthony.ai_goyslop.controller;
import anthony.ai_goyslop.entity.Planet;
import anthony.ai_goyslop.service.PlanetService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/planets")
public class PlanetController {

    private final PlanetService planetService;

    public PlanetController(PlanetService planetService) {
        this.planetService = planetService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public Planet createPlanet(@RequestBody Planet planet) {
        return planetService.createPlanet(planet);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public List<Planet> getAllPlanets() {
        return planetService.getAllPlanets();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public Planet getPlanetById(@PathVariable Long id) {
        return planetService.getPlanetById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public Planet updatePlanet(@PathVariable Long id, @RequestBody Planet planet) {
        return planetService.updatePlanet(id, planet);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public void deletePlanet(@PathVariable Long id) {
        planetService.deletePlanet(id);
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public List<Planet> getPlanetsByType(@PathVariable String type) {
        return planetService.getPlanetsByType(type);
    }

    @GetMapping("/{id}/fields")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public PlanetFieldsDTO getPlanetFields(@PathVariable Long id) {
        Planet planet = planetService.getPlanetById(id);
        return new PlanetFieldsDTO(planet.getName(), planet.getMassKg());
    }

    public record PlanetFieldsDTO(String name, Double massKg) {}
}