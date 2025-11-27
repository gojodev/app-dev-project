package com.example.app_dev_project.repositories;

import com.example.app_dev_project.dtos.PlanetNameAndMass;
import com.example.app_dev_project.entities.Planet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanetRepository extends JpaRepository<Planet, Integer> {

    Optional<Planet> findByName(String name);

    List<Planet> findByType(String type);

    @Query("SELECT new com.example.app_dev_project.dtos.PlanetNameAndMass(p.name, p.massKg) FROM Planet p")
    List<PlanetNameAndMass> findAllNameAndMass();
}

