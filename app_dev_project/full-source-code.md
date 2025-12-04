## PROJECT STRUCTURE - Copy these files to your Spring Boot project

Below is the complete file structure. Create directories matching the paths and paste each file's content.

---

## ROOT: pom.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.universe</groupId>
    <artifactId>planet-api</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <name>Planet Universe API</name>
    <description>REST and GraphQL API for managing planets, moons, and users</description>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>

    <properties>
        <java.version>17</java.version>
        <graphql.version>20.1</graphql.version>
    </properties>

    <dependencies>
        <!-- Spring Boot Starters -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-security</artifactId>
        </dependency>

        <!-- GraphQL -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-graphql</artifactId>
        </dependency>

        <!-- Database -->
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- Password Hashing -->
        <dependency>
            <groupId>org.springframework.security</groupId>
            <artifactId>spring-security-crypto</artifactId>
        </dependency>

        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>

        <!-- Testing -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>

        <!-- AspectJ for AOP Logging -->
        <dependency>
            <groupId>org.springframework</groupId>
            <artifactId>spring-aop</artifactId>
        </dependency>

        <dependency>
            <groupId>org.aspectj</groupId>
            <artifactId>aspectjweaver</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

---

## ENTITIES

### src/main/java/com/universe/entity/Planet.java

```java
package com.universe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "planets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Planet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long planetId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private Double radiusKm;

    @Column(nullable = false)
    private Double massKg;

    @Column(nullable = false)
    private Double orbitalPeriodDays;
}
```

### src/main/java/com/universe/entity/Moon.java

```java
package com.universe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "moons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long moonId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double diameterKm;

    @Column(nullable = false)
    private Double orbitalPeriodDays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "planet_id", nullable = false)
    private Planet planet;
}
```

### src/main/java/com/universe/entity/User.java

```java
package com.universe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private Boolean enabled = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum Role {
        ADMIN, STAFF, STUDENT
    }
}
```

---

## REPOSITORIES

### src/main/java/com/universe/repository/PlanetRepository.java

```java
package com.universe.repository;

import com.universe.entity.Planet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlanetRepository extends JpaRepository<Planet, Long> {
    List<Planet> findByType(String type);
}
```

### src/main/java/com/universe/repository/MoonRepository.java

```java
package com.universe.repository;

import com.universe.entity.Moon;
import com.universe.entity.Planet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MoonRepository extends JpaRepository<Moon, Long> {
    List<Moon> findByPlanet(Planet planet);
    Long countByPlanet(Planet planet);
}
```

### src/main/java/com/universe/repository/UserRepository.java

```java
package com.universe.repository;

import com.universe.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
```

---

## SERVICES

### src/main/java/com/universe/service/PlanetService.java

```java
package com.universe.service;

import com.universe.entity.Planet;
import com.universe.repository.PlanetRepository;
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
```

### src/main/java/com/universe/service/MoonService.java

```java
package com.universe.service;

import com.universe.entity.Moon;
import com.universe.entity.Planet;
import com.universe.repository.MoonRepository;
import com.universe.repository.PlanetRepository;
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
```

### src/main/java/com/universe/service/UserService.java

```java
package com.universe.service;

import com.universe.entity.User;
import com.universe.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }
}
```

---

## SECURITY

### src/main/java/com/universe/security/SecurityConfig.java

```java
package com.universe.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/graphql").permitAll()
                .requestMatchers("/h2-console/**").permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic()
            .and()
            .headers().frameOptions().disable();

        return http.build();
    }
}
```

### src/main/java/com/universe/security/CustomUserDetailsService.java

```java
package com.universe.security;

import com.universe.entity.User;
import com.universe.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPassword(),
            user.getEnabled(),
            true, true, true,
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
    }
}
```

---

## CONTROLLERS

### src/main/java/com/universe/controller/PlanetController.java

```java
package com.universe.controller;

import com.universe.entity.Planet;
import com.universe.service.PlanetService;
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
```

### src/main/java/com/universe/controller/MoonController.java

```java
package com.universe.controller;

import com.universe.entity.Moon;
import com.universe.service.MoonService;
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
```

---

## GRAPHQL

### src/main/java/com/universe/graphql/PlanetController.java

```java
package com.universe.graphql;

import com.universe.entity.Planet;
import com.universe.entity.Moon;
import com.universe.service.PlanetService;
import com.universe.service.MoonService;
import com.universe.service.UserService;
import com.universe.entity.User;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class PlanetController {

    private final PlanetService planetService;
    private final MoonService moonService;
    private final UserService userService;

    public PlanetController(PlanetService planetService, MoonService moonService, UserService userService) {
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
```

### src/main/resources/graphql/schema.graphqls

```graphql
type Query {
    findPlanetById(id: ID!): Planet
    findAllPlanets: [Planet!]!
    findUserById(id: ID!): User
}

type Mutation {
    createPlanet(name: String!, type: String!, radiusKm: Float!, massKg: Float!, orbitalPeriodDays: Float!): Planet!
    createUser(username: String!, password: String!, role: String!): User!
}

type Planet {
    planetId: ID!
    name: String!
    type: String!
    radiusKm: Float!
    massKg: Float!
    orbitalPeriodDays: Float!
}

type User {
    userId: ID!
    username: String!
    role: String!
    enabled: Boolean!
    createdAt: String
    updatedAt: String
}
```

---

## AOP & LOGGING

### src/main/java/com/universe/aspect/LoggingAspect.java

```java
package com.universe.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.AfterThrowing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Pointcut 1: Log before all repository operations
    @Before("execution(* com.universe.repository.*.*(..)) && !execution(* com.universe.repository.*.findAll())")
    public void logBeforeRepositoryOperation(JoinPoint joinPoint) {
        logger.info("POINTCUT 1 - Repository Operation Started: {} with args: {}",
            joinPoint.getSignature().getName(), joinPoint.getArgs());
    }

    // Pointcut 2: Log after successful REST controller operations
    @AfterReturning(pointcut = "execution(* com.universe.controller.*.*(..)) && !execution(* com.universe.controller.*.get*())", 
                    returning = "result")
    public void logAfterControllerOperation(JoinPoint joinPoint, Object result) {
        logger.info("POINTCUT 2 - REST Operation Completed: {} returning: {}",
            joinPoint.getSignature().getName(), result != null ? result.getClass().getSimpleName() : "void");
    }

    // Pointcut 3: Log exceptions in service layer
    @AfterThrowing(pointcut = "execution(* com.universe.service.*.*(..))", throwing = "exception")
    public void logAfterException(JoinPoint joinPoint, Exception exception) {
        logger.error("POINTCUT 3 - Service Exception in: {} - Message: {}",
            joinPoint.getSignature().getName(), exception.getMessage());
    }
}
```

---

## CONFIGURATION

### src/main/java/com/universe/PlanetApiApplication.java

```java
package com.universe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class PlanetApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlanetApiApplication.class, args);
    }
}
```

### src/main/java/com/universe/config/DataInitializer.java

```java
package com.universe.config;

import com.universe.entity.Planet;
import com.universe.entity.Moon;
import com.universe.entity.User;
import com.universe.repository.PlanetRepository;
import com.universe.repository.MoonRepository;
import com.universe.repository.UserRepository;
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
```

### src/main/resources/application.properties

```properties
spring.application.name=planet-api
server.port=8080

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# GraphQL Configuration
spring.graphql.graphiql.enabled=true
spring.graphql.graphiql.path=/graphiql
spring.graphql.schema.locations=classpath:graphql/

# Logging
logging.level.root=INFO
logging.level.com.universe=DEBUG
logging.level.org.springframework.security=DEBUG
```

---

## QUICK START GUIDE

1. **Create Spring Boot Project** using Spring Initializr or create manually
2. **Copy pom.xml** to project root
3. **Create package structure**: `src/main/java/com/universe/` with subdirectories:
   - `entity/`
   - `repository/`
   - `service/`
   - `controller/`
   - `graphql/`
   - `security/`
   - `aspect/`
   - `config/`

4. **Copy all Java files** to respective packages
5. **Create GraphQL directory**: `src/main/resources/graphql/`
6. **Copy schema.graphqls** to graphql directory
7. **Copy application.properties** to `src/main/resources/`
8. **Run**: `mvn clean install && mvn spring-boot:run`

## TESTING ENDPOINTS

### REST API (Basic Auth Required)
- **Create Planet**: `POST http://localhost:8080/api/planets`
- **Get All**: `GET http://localhost:8080/api/planets`
- **Get by ID**: `GET http://localhost:8080/api/planets/1`
- **Update**: `PUT http://localhost:8080/api/planets/1`
- **Delete**: `DELETE http://localhost:8080/api/planets/1`
- **By Type**: `GET http://localhost:8080/api/planets/type/terrestrial`

### GraphQL
- **Endpoint**: `http://localhost:8080/graphql`
- **IDE**: `http://localhost:8080/graphiql`

### H2 Console
- **URL**: `http://localhost:8080/h2-console`

### Credentials
- **Admin**: username=admin, password=admin123
- **Staff**: username=staff, password=staff123
- **Student**: username=student, password=student123
