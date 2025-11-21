package com.example.app_dev_project.repositories;

import com.example.app_dev_project.entities.Planet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanetRepository extends JpaRepository<Planet,Integer> {

}
