package com.example.app_dev_project.dtos;

import java.util.List;

public record PlanetDTO(
        int planetId,
        String name,
        String type,
        int radius,
        int mass,
        int orbitalPeriod,
        List<MoonDTO> moons
) {
}
