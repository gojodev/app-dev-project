package com.example.app_dev_project.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record PlanetCreateDTO(
        @NotBlank(message = "Planet Name is required")
        @NotEmpty(message = "Planet name cannot be blank")
        String name,
        @NotBlank(message = "Planet Type is required")
        @NotEmpty(message = "Planet Type cannot be blank")
        String type,
        @NotBlank(message = "Planet Radius is required")
        @NotEmpty(message = "Planet Radius cannot be blank")
        int radius,
        @NotBlank(message = "Planet Mass is required")
        @NotEmpty(message = "Planet Mass cannot be blank")
        int mass,
        @NotBlank(message = "Planet Orbital Period is required")
        @NotEmpty(message = "Planet Orbital Period cannot be blank")
        int orbitalPeriod
) {
}
