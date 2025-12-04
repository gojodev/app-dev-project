# Spring Boot Planet Universe API - Implementation Summary

## Overview
Complete implementation of a Spring Boot REST API and GraphQL server for managing planets, moons, and users with authentication and role-based access control (RBAC).

---

## Files Created

### Core Configuration
- **pom.xml** - Maven configuration with Spring Boot 3.2.0, Spring Security, GraphQL, JPA, and AspectJ dependencies for AOP logging.

### Entities (Task 1 - Database Design)
- **src/main/java/com/universe/entity/Planet.java** - Entity with @Table(planets), 6 attributes (planetId, name, type, radiusKm, massKg, orbitalPeriodDays).
- **src/main/java/com/universe/entity/Moon.java** - Entity with @ManyToOne relationship to Planet, 5 attributes (moonId, name, diameterKm, orbitalPeriodDays, planet_id FK).
- **src/main/java/com/universe/entity/User.java** - Entity for security with Role enum (ADMIN, STAFF, STUDENT), timestamps for created_at/updated_at, enabled flag.

### Repositories (Data Access Layer)
- **src/main/java/com/universe/repository/PlanetRepository.java** - JpaRepository with findByType(String) query method.
- **src/main/java/com/universe/repository/MoonRepository.java** - JpaRepository with findByPlanet(Planet) and countByPlanet(Planet) methods.
- **src/main/java/com/universe/repository/UserRepository.java** - JpaRepository with findByUsername(String) for authentication.

### REST API Controllers (Task 2 - REST Endpoints)
- **src/main/java/com/universe/controller/PlanetController.java** - 7 endpoints: POST (create), GET all, GET by ID, PUT (update), DELETE, GET by type, GET specific fields (name, mass_kg).
- **src/main/java/com/universe/controller/MoonController.java** - 6 endpoints: POST (create with planet validation), GET all, GET by ID, DELETE, GET by planet name, count moons by planet.
- **@PreAuthorize annotations** enforce role-based access: ADMIN/STAFF can write, all can read for planets/moons, STUDENT read-only.

### Services (Business Logic)
- **src/main/java/com/universe/service/PlanetService.java** - CRUD operations plus getPlanetsByType(String) filtering.
- **src/main/java/com/universe/service/MoonService.java** - CRUD operations, planet existence validation, getMoonsByPlanetName(), countMoonsByPlanetName().
- **src/main/java/com/universe/service/UserService.java** - createUser with BCrypt password encoding, getUserById().

### Security (Task 3 - Security Configuration)
- **src/main/java/com/universe/security/SecurityConfig.java** - @EnableWebSecurity with BCryptPasswordEncoder, DaoAuthenticationProvider, centralized URL-based security config using @PreAuthorize annotations.
- **src/main/java/com/universe/security/CustomUserDetailsService.java** - Implements UserDetailsService to load users from database with ROLE_ prefix for authorities.

### GraphQL (Task 2 - GraphQL Mutations/Queries)
- **src/main/java/com/universe/graphql/PlanetController.java** - @Controller with @QueryMapping (findPlanetById, findAllPlanets, findUserById) and @MutationMapping (createPlanet, createUser) secured with @PreAuthorize.
- **src/main/resources/graphql/schema.graphqls** - GraphQL schema defining Query, Mutation, Planet, and User types with proper scalar types.

### AOP & Logging (Task 4 - Separation of Concerns)
- **src/main/java/com/universe/aspect/LoggingAspect.java** - Three @Aspect logging pointcuts: (1) before repository operations, (2) after REST controller write operations, (3) after exceptions in service layer.
- **@EnableAspectJAutoProxy** annotation in main application class to activate AOP proxying.

### Configuration & Initialization
- **src/main/java/com/universe/PlanetApiApplication.java** - Main Spring Boot application entry point with @EnableAspectJAutoProxy for AOP.
- **src/main/java/com/universe/config/DataInitializer.java** - @Bean CommandLineRunner that preloads 3 sample users (admin, staff, student) and 7 sample planets/moons via H2 in-memory database.
- **src/main/resources/application.properties** - H2 in-memory database config, JPA/Hibernate settings, GraphQL endpoint at /graphql, logging levels.

---

## Functional Requirements Completed

### Task 1: Entities ✓
- Planet, Moon, User entities with correct attributes and relationships.
- Moon has foreign key to Planet with @ManyToOne relationship.
- User includes role enum and security fields.

### Task 2: REST & GraphQL APIs ✓
- **REST**: 13 endpoints across planets/moons with CRUD + filtering.
- **GraphQL**: Query and Mutation resolvers for planets and user management.
- Sample data preloaded via DataInitializer for Swagger/Postman testing.

### Task 3: Security ✓
- Spring Security with Basic Authentication enabled.
- Role-based access control: ADMIN (full), STAFF (create/update/delete), STUDENT (read-only).
- BCrypt password hashing via PasswordEncoder bean.
- Centralized security config with @PreAuthorize annotations on endpoints.

### Task 4: AOP & Logging ✓
- Three distinct logging pointcuts demonstrating separation of concerns:
  1. Repository operation tracing
  2. REST controller operation tracking
  3. Service layer exception logging
- Centralized logging handled by @Aspect component.

---

## Testing
- Access REST endpoints: `http://localhost:8080/api/planets`, `http://localhost:8080/api/moons`
- GraphQL endpoint: `http://localhost:8080/graphql` (with GraphiQL IDE)
- H2 console: `http://localhost:8080/h2-console`
- Credentials: admin/admin123, staff/staff123, student/student123
- Use Basic Auth in headers for endpoint testing.
