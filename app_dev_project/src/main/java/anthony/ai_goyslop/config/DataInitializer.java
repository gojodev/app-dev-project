package anthony.ai_goyslop.config;

import anthony.ai_goyslop.entity.Moon;
import anthony.ai_goyslop.entity.Planet;
import anthony.ai_goyslop.entity.User;
import anthony.ai_goyslop.repository.MoonRepository;
import anthony.ai_goyslop.repository.PlanetRepository;
import anthony.ai_goyslop.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeData(PlanetRepository planetRepository,
                                            MoonRepository moonRepository,
                                            UserRepository userRepository,
                                            PasswordEncoder passwordEncoder) {
        return args -> {
            // Create sample users
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.ADMIN);
            admin.setEnabled(true);
            userRepository.save(admin);

            User staff = new User();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("staff123"));
            staff.setRole(User.Role.STAFF);
            staff.setEnabled(true);
            userRepository.save(staff);

            User student = new User();
            student.setUsername("student");
            student.setPassword(passwordEncoder.encode("student123"));
            student.setRole(User.Role.STUDENT);
            student.setEnabled(true);
            userRepository.save(student);

            // Create sample planets
            Planet earth = new Planet();
            earth.setName("Earth");
            earth.setType("terrestrial");
            earth.setRadiusKm(6371.0);
            earth.setMassKg(5.972e24);
            earth.setOrbitalPeriodDays(365.25);
            planetRepository.save(earth);

            Planet jupiter = new Planet();
            jupiter.setName("Jupiter");
            jupiter.setType("gas giant");
            jupiter.setRadiusKm(69911.0);
            jupiter.setMassKg(1.898e27);
            jupiter.setOrbitalPeriodDays(4332.59);
            planetRepository.save(jupiter);

            Planet mars = new Planet();
            mars.setName("Mars");
            mars.setType("terrestrial");
            mars.setRadiusKm(3389.5);
            mars.setMassKg(6.417e23);
            mars.setOrbitalPeriodDays(687.0);
            planetRepository.save(mars);

            // Create sample moons
            Moon moon = new Moon();
            moon.setName("Moon");
            moon.setDiameterKm(3474.8);
            moon.setOrbitalPeriodDays(27.32);
            moon.setPlanet(earth);
            moonRepository.save(moon);

            Moon io = new Moon();
            io.setName("Io");
            io.setDiameterKm(3643.2);
            io.setOrbitalPeriodDays(1.77);
            io.setPlanet(jupiter);
            moonRepository.save(io);

            Moon europa = new Moon();
            europa.setName("Europa");
            europa.setDiameterKm(3121.6);
            europa.setOrbitalPeriodDays(3.55);
            europa.setPlanet(jupiter);
            moonRepository.save(europa);

            Moon phobos = new Moon();
            phobos.setName("Phobos");
            phobos.setDiameterKm(22.4);
            phobos.setOrbitalPeriodDays(0.318);
            phobos.setPlanet(mars);
            moonRepository.save(phobos);
        };
    }
}