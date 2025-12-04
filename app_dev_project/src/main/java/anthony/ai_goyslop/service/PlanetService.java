package anthony.ai_goyslop.service;

import anthony.ai_goyslop.entity.Planet;
import anthony.ai_goyslop.repository.PlanetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlanetService {

    private final PlanetRepository planetRepository;

    public PlanetService(PlanetRepository planetRepository) {
        this.planetRepository = planetRepository;
    }

    public Planet createPlanet(Planet planet) {
        return planetRepository.save(planet);
    }

    public List<Planet> getAllPlanets() {
        return planetRepository.findAll();
    }

    public Planet getPlanetById(Long id) {
        return planetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Planet not found with ID: " + id));
    }

    public Planet updatePlanet(Long id, Planet planetDetails) {
        Planet planet = getPlanetById(id);
        if (planetDetails.getName() != null) planet.setName(planetDetails.getName());
        if (planetDetails.getType() != null) planet.setType(planetDetails.getType());
        if (planetDetails.getRadiusKm() != null) planet.setRadiusKm(planetDetails.getRadiusKm());
        if (planetDetails.getMassKg() != null) planet.setMassKg(planetDetails.getMassKg());
        if (planetDetails.getOrbitalPeriodDays() != null) planet.setOrbitalPeriodDays(planetDetails.getOrbitalPeriodDays());
        return planetRepository.save(planet);
    }

    public void deletePlanet(Long id) {
        planetRepository.deleteById(id);
    }

    public List<Planet> getPlanetsByType(String type) {
        return planetRepository.findByType(type);
    }
}