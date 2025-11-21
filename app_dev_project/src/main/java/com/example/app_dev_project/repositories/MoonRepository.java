package com.example.app_dev_project.repositories;

import com.example.app_dev_project.entities.Moon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MoonRepository extends JpaRepository<Moon,Integer> {
}
