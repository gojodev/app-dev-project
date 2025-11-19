package com.example.app_dev_project.dtos;

public record MoonDTO(
    int moonId,
    String name,
    int diameter,
    int orbitalPeriod,
    PlanetDTO planet
) {
}
