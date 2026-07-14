package com.example.greenhouse_telemetries.DTO.telemetry;

import java.time.Instant;
import java.util.UUID;

public record TelemetryDTO(
        UUID id,
        UUID deviceId,
        double temperature,
        double airHumidity,
        double soilHumidity,
        double illumination,
        Instant createdAt
) {}
