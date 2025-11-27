package com.example.app_dev_project.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "moons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "moon_id")
    private Integer moonId;

    @Column(name = "moon_name", unique = true, nullable = false, length = 50)
    private String name;

    @Column(name = "moon_radius")
    private Integer diameterKm;

    @Column(name = "moon_orbital_period")
    private Integer orbitalPeriodDays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "planet_id")
    @JsonBackReference
    private Planet planet;
}

