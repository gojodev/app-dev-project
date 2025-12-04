package anthony.ai_goyslop.graphql;
import anthony.ai_goyslop.entity.Planet;
import anthony.ai_goyslop.entity.User;
import anthony.ai_goyslop.service.MoonService;
import anthony.ai_goyslop.service.PlanetService;
import anthony.ai_goyslop.service.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class PlanetGraphQLController {

    private final PlanetService planetService;
    private final MoonService moonService;
    private final UserService userService;

    public PlanetGraphQLController(PlanetService planetService, MoonService moonService, UserService userService) {
        this.planetService = planetService;
        this.moonService = moonService;
        this.userService = userService;
    }

    // Queries
    @QueryMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public Planet findPlanetById(@Argument Long id) {
        return planetService.getPlanetById(id);
    }

    @QueryMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'STUDENT')")
    public List<Planet> findAllPlanets() {
        return planetService.getAllPlanets();
    }

    // Mutations
    @MutationMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public Planet createPlanet(@Argument String name, @Argument String type,
                               @Argument Double radiusKm, @Argument Double massKg,
                               @Argument Double orbitalPeriodDays) {
        Planet planet = new Planet();
        planet.setName(name);
        planet.setType(type);
        planet.setRadiusKm(radiusKm);
        planet.setMassKg(massKg);
        planet.setOrbitalPeriodDays(orbitalPeriodDays);
        return planetService.createPlanet(planet);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User createUser(@Argument String username, @Argument String password, @Argument String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(User.Role.valueOf(role));
        return userService.createUser(user);
    }

    @QueryMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User findUserById(@Argument Long id) {
        return userService.getUserById(id);
    }
}