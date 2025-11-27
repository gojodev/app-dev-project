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
public class MoonCreateDTO {

    @NotBlank(message = "Moon name is required")
    @Size(max = 50, message = "Moon name must not exceed 50 characters")
    private String name;

    @NotNull(message = "Diameter is required")
    private Integer diameterKm;

    @NotNull(message = "Orbital period is required")
    private Integer orbitalPeriodDays;

    @NotNull(message = "Planet ID is required")
    private Integer planetId;
}

