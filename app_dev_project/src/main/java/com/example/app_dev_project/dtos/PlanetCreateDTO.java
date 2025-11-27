package com.example.app_dev_project.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanetCreateDTO {

    @NotBlank(message = "Planet name is required")
    @Size(max = 50, message = "Planet name must not exceed 50 characters")
    private String name;

    @Size(max = 50, message = "Planet type must not exceed 50 characters")
    private String type;

    @NotNull(message = "Radius is required")
    private Integer radiusKm;

    @NotNull(message = "Mass is required")
    private Integer massKg;

    @NotNull(message = "Orbital period is required")
    private Integer orbitalPeriodDays;
}

