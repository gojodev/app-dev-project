package com.example.app_dev_project.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Planet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "planet_id")
    private Integer planetId;

    @Column(name = "planet_name", unique = true, nullable = false, length = 50)
    private String name;

    @Column(name = "planet_type", length = 50)
    private String type;

    @Column(name = "planet_radius")
    private Integer radiusKm;

    @Column(name = "planet_mass")
    private Integer massKg;

    @Column(name = "planet_orbital_period")
    private Integer orbitalPeriodDays;

    @OneToMany(mappedBy = "planet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Moon> moons = new ArrayList<>();
}

