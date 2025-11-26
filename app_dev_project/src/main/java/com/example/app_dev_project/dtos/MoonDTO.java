package com.example.app_dev_project.dtos;

public record MoonDTO(
    int moonId,
    String name,
    int radius,
    int orbitalPeriod,
    PlanetDTO planet
) {
}
