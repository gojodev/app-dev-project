package anthony.ai_goyslop.service;

import anthony.ai_goyslop.entity.Moon;
import anthony.ai_goyslop.entity.Planet;
import anthony.ai_goyslop.repository.MoonRepository;
import anthony.ai_goyslop.repository.PlanetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MoonService {

    private final MoonRepository moonRepository;
    private final PlanetRepository planetRepository;

    public MoonService(MoonRepository moonRepository, PlanetRepository planetRepository) {
        this.moonRepository = moonRepository;
        this.planetRepository = planetRepository;
    }

    public Moon createMoon(Moon moon) {
        if (moon.getPlanet() == null || moon.getPlanet().getPlanetId() == null) {
            throw new IllegalArgumentException("Planet must exist for moon creation");
        }
        Planet planet = planetRepository.findById(moon.getPlanet().getPlanetId())
                .orElseThrow(() -> new RuntimeException("Planet not found"));
        moon.setPlanet(planet);
        return moonRepository.save(moon);
    }

    public List<Moon> getAllMoons() {
        return moonRepository.findAll();
    }

    public Moon getMoonById(Long id) {
        return moonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moon not found with ID: " + id));
    }

    public void deleteMoon(Long id) {
        moonRepository.deleteById(id);
    }

    public List<Moon> getMoonsByPlanetName(String planetName) {
        Planet planet = planetRepository.findAll().stream()
                .filter(p -> p.getName().equalsIgnoreCase(planetName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Planet not found: " + planetName));
        return moonRepository.findByPlanet(planet);
    }

    public Long countMoonsByPlanetName(String planetName) {
        Planet planet = planetRepository.findAll().stream()
                .filter(p -> p.getName().equalsIgnoreCase(planetName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Planet not found: " + planetName));
        return moonRepository.countByPlanet(planet);
    }
}
