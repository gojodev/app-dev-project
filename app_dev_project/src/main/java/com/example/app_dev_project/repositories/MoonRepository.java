package com.example.app_dev_project.repositories;

import com.example.app_dev_project.entities.Moon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MoonRepository extends JpaRepository<Moon, Integer> {

    Optional<Moon> findByName(String name);

    @Query("SELECT m FROM Moon m WHERE m.planet.planetId = :planetId")
    List<Moon> findByPlanetId(@Param("planetId") Integer planetId);

    @Query("SELECT m FROM Moon m WHERE m.planet.name = :planetName")
    List<Moon> findByPlanetName(@Param("planetName") String planetName);

    @Query("SELECT COUNT(m) FROM Moon m WHERE m.planet.planetId = :planetId")
    Long countByPlanetId(@Param("planetId") Integer planetId);
}

