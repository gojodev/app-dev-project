# Project Implementation Changes

## Summary
This document outlines all changes made to implement the functional requirements for Tasks 1-4 of the Spring Boot project, including entity management, REST APIs, security, and AOP logging.

---

## 1. Database Schema & Configuration

### `src/main/resources/schema.sql`
- Created database schema for users, planets, and moons tables
- Defined foreign key relationships between moons and planets

### `src/main/resources/data.sql`
- Seeded sample data for 3 users (admin, staff, student) with BCrypt hashed passwords
- Added sample planets (Earth, Mars, Jupiter) and their moons
- Credentials: admin/admin123, staff/staff123, student/student123

### `src/main/resources/application.properties`
- Configured H2 database settings
- Enabled SQL initialization and JPA configuration
- Set up AOP and logging properties

### `src/main/resources/graphql/schema.graphqls`
- Defined GraphQL schema for User queries and mutations
- ADMIN-only access for user management operations
- **FIXED**: Corrected malformed type definitions (fields were outside type brackets)

---

## 2. Entity Classes (Task 1)

### `entities/User.java`
- User entity with id, username, password (hashed), role, and enabled fields
- Supports ADMIN, STAFF, and STUDENT roles for security

### `entities/Planet.java`
- Planet entity with planetId, name, type, radiusKm, massKg, orbitalPeriodDays
- One-to-many relationship with Moon entities
- Uses JsonManagedReference to handle JSON serialization

### `entities/Moon.java`
- Moon entity with moonId, name, diameterKm, orbitalPeriodDays
- Many-to-one relationship with Planet
- Uses JsonBackReference to prevent circular references

---

## 3. Repository Layer

### `repositories/UserRepository.java`
- JPA repository for User entity
- Custom method: findByUsername() for authentication

### `repositories/PlanetRepository.java`
- JPA repository for Planet entity
- Custom methods: findByName(), findByType(), findAllNameAndMass()
- Custom JPQL query for projecting specific fields

### `repositories/MoonRepository.java`
- JPA repository for Moon entity
- Custom queries: findByPlanetId(), findByPlanetName(), countByPlanetId()
- Uses @Query annotations for complex operations

---

## 4. DTOs & Mappers

### `dtos/PlanetCreateDTO.java`
- DTO for planet creation with validation annotations (@NotBlank, @NotNull, @Size)

### `dtos/PlanetDTO.java`
- DTO for planet responses including nested moon data

### `dtos/PlanetNameAndMass.java`
- Projection DTO for returning only name and mass fields

### `dtos/MoonCreateDTO.java`
- DTO for moon creation with validation and required planetId

### `dtos/MoonDTO.java`
- DTO for moon responses including planet reference

### `dtos/Mappers.java`
- Utility class with static methods for entity-DTO conversions
- Handles bidirectional relationships properly

---

## 5. Service Layer

### `services/PlanetService.java` & `services/PlanetServiceImpl.java`
- Business logic for planet CRUD operations
- Methods: createPlanet, getAllPlanets, getPlanetById, updatePlanet, deletePlanet
- Additional methods: getPlanetsByType, getPlanetNamesAndMasses
- @Transactional annotations for proper transaction management

### `services/MoonService.java` & `services/MoonServiceImpl.java`
- Business logic for moon CRUD operations
- Methods: createMoon, getAllMoons, getMoonById, deleteMoon
- Additional methods: getMoonsByPlanetName, countMoonsByPlanetId
- Validates planet existence before creating moons

---

## 6. REST Controllers (Task 2)

### `controller/PlanetController.java`
- REST endpoints for all planet operations
- POST /api/planets - Create planet (ADMIN/STAFF)
- GET /api/planets - Retrieve all planets (ALL authenticated users)
- GET /api/planets/{id} - Get planet by ID (ALL authenticated users)
- PUT /api/planets/{id} - Update planet (ADMIN/STAFF)
- DELETE /api/planets/{id} - Delete planet (ADMIN/STAFF)
- GET /api/planets/type/{type} - Filter by type (ALL authenticated users)
- GET /api/planets/names-and-masses - Get specific fields (ALL authenticated users)

### `controller/MoonController.java`
- REST endpoints for all moon operations
- POST /api/moons - Create moon (ADMIN/STAFF)
- GET /api/moons - Retrieve all moons (ALL authenticated users)
- GET /api/moons/{id} - Get moon by ID (ALL authenticated users)
- DELETE /api/moons/{id} - Delete moon (ADMIN/STAFF)
- GET /api/moons/planet/{planetName} - Get moons by planet (ALL authenticated users)
- GET /api/moons/count/planet/{planetId} - Count moons (ALL authenticated users)

### `controller/UserGraphQLController.java`
- GraphQL controller for user management (ADMIN only)
- Query: findUserById - Find user by ID
- Mutation: createUser - Create new user with encrypted password

---

## 7. Security Implementation (Task 3)

### `security/SecurityConfig.java`
- Basic Authentication configured
- Role-based access control using @PreAuthorize annotations
- URL-based security with HttpSecurity configuration
- BCrypt password encoder bean
- Method security enabled with @EnableMethodSecurity
- Permits H2 console and Swagger UI for development

### `security/CustomUserDetailsService.java`
- Implements UserDetailsService for loading user details from database
- Converts User entity to Spring Security UserDetails
- Adds ROLE_ prefix for role-based authorization

---

## 8. Exception Handling

### `exceptions/NotFoundException.java`
- Custom exception for resource not found scenarios

### `exceptions/ExceptionHandler.java`
- Centralized exception handling using @ControllerAdvice
- Handles NotFoundException (404)
- Handles MethodArgumentNotValidException for validation errors (400)
- Global exception handler for unexpected errors (500)
- Returns consistent error response structure with timestamp

---

## 9. AOP Logging (Task 4)

### `aop/LoggingAspect.java`
- Aspect-oriented programming for cross-cutting concerns
- **Pointcut 1**: Logs all controller method calls with @Before advice
- **Pointcut 2**: Logs service method execution time with @Around advice
- **Pointcut 3**: Logs repository method results with @AfterReturning advice
- Demonstrates separation of concerns principle

---

## 10. Utility Classes

### `util/PasswordHashGenerator.java`
- Utility for generating BCrypt password hashes
- Used for creating hashed passwords for data.sql seeding

---

## 11. Main Application

### `AppDevProjectApplication.java`
- Spring Boot main application class with @SpringBootApplication annotation
- Entry point for the application

---

## 12. Maven Dependencies Added

### `pom.xml`
- spring-boot-starter-graphql - GraphQL support for user management
- All other required dependencies were already present

---

## Technical Highlights

✅ **Entities**: Proper JPA relationships with bidirectional mappings
✅ **REST APIs**: Complete CRUD operations for planets and moons
✅ **GraphQL**: User management queries and mutations
✅ **Security**: BCrypt password hashing, role-based access control (ADMIN/STAFF/STUDENT)
✅ **Validation**: Jakarta validation annotations on DTOs
✅ **Exception Handling**: Centralized @ControllerAdvice with meaningful error responses
✅ **AOP**: 3 distinct pointcuts demonstrating logging concerns
✅ **Best Practices**: Layered architecture (Controller → Service → Repository)
✅ **Transaction Management**: @Transactional annotations on service methods
✅ **Documentation Ready**: Swagger/OpenAPI integration

---

## Files Created

**Total: 26 Java files + 4 resource files = 30 files**

- 3 Entity classes
- 3 Repository interfaces  
- 6 DTO classes + 1 Mapper utility
- 2 Service interfaces + 2 Service implementations
- 3 Controller classes
- 2 Security configuration classes
- 2 Exception classes
- 1 AOP Aspect class
- 1 Utility class
- 1 Main application class
- 4 Resource files (application.properties, schema.sql, data.sql, schema.graphqls)

---

## Testing the Application

1. Start the application: `./mvnw spring-boot:run`
2. Access Swagger UI: `http://localhost:8080/swagger-ui.html`
3. Access H2 Console: `http://localhost:8080/h2-console`
4. GraphQL endpoint: `http://localhost:8080/graphql`
5. Use credentials: admin/admin123, staff/staff123, or student/student123

---

*All functional requirements for Tasks 1-4 have been successfully implemented.*

