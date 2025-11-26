package com.example.app_dev_project.repositories;

import com.example.app_dev_project.entities.Planet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PlanetRepository extends JpaRepository<Planet,Integer> {
    @Transactional
    @Modifying
    @Query("DELETE FROM Planet p WHERE p.planetId = :id")
    int deleteById(@Param("id") int id);

    List<Planet> findAllByPlanetTypeIgnoreCase(String planetType);
}
