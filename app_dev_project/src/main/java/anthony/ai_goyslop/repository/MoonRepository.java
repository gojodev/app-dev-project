package anthony.ai_goyslop.repository;

import anthony.ai_goyslop.entity.Moon;
import anthony.ai_goyslop.entity.Planet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MoonRepository extends JpaRepository<Moon, Long> {
    List<Moon> findByPlanet(Planet planet);
    Long countByPlanet(Planet planet);
}
