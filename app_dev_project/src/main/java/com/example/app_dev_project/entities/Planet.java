package com.example.app_dev_project.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="planets")
public class Planet {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int planetId;
    private String planetName;
    private String planetType;
    private int planetRadius;
    private int planetMass;
    private int planetOrbitalPeriod;

    @OneToMany(mappedBy = "planet",  fetch = FetchType.LAZY)
    private List<Moon> moons;
}
