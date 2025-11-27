package com.example.app_dev_project.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoonDTO {

    private Integer moonId;
    private String name;
    private Integer diameterKm;
    private Integer orbitalPeriodDays;
    private Integer planetId;
    private String planetName;
}

