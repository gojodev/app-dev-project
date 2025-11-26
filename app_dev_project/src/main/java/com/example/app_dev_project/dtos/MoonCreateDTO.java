package com.example.app_dev_project.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record MoonCreateDTO(

        @NotBlank(message = "Moon Name is required")
        @NotEmpty(message = "Moon name cannot be blank")
        String name,

        @NotBlank(message = "Moon Radius is required")
        @NotEmpty(message = "Moon Radius cannot be blank")
        int radius,

        @NotBlank(message = "Moon Orbital Period is required")
        @NotEmpty(message = "Moon Orbital Period cannot be blank")
        int orbitalPeriod,

        @NotBlank(message = "Moon Orbital Period is required")
        @NotEmpty(message = "Moon Orbital Period cannot be blank")
        int planetId
) {
}
