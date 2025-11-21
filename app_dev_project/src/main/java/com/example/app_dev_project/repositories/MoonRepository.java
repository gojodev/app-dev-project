package com.example.app_dev_project.repositories;


import com.example.app_dev_project.entities.Moon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface MoonRepository extends JpaRepository<Moon,Integer> {
    Optional<Moon> findMoonByMoonId(int moonId);

    @Transactional
    @Modifying
    @Query("DELETE FROM Moon m WHERE m.moonId = :id")
    int deleteById(@Param("id") int id);

    List<Moon> findByPlanet_PlanetNameIgnoreCase(String planetName);
}
