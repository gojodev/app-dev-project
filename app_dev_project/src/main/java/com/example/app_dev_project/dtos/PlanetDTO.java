package com.example.app_dev_project.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanetDTO {

    private Integer planetId;
    private String name;
    private String type;
    private Integer radiusKm;
    private Integer massKg;
    private Integer orbitalPeriodDays;
    private List<MoonDTO> moons;
}

