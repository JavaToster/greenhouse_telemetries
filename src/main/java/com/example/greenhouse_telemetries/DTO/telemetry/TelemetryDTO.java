package com.example.greenhouse_telemetries.DTO.telemetry;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "Telemetry data collected from greenhouse device sensors")
public record TelemetryDTO(

        @Schema(
                description = "Unique telemetry record identifier",
                example = "550e8400-e29b-41d4-a716-446655440000"
        )
        UUID id,


        @Schema(
                description = "Device identifier that sent telemetry",
                example = "550e8400-e29b-41d4-a716-446655440000"
        )
        UUID deviceId,


        @Schema(
                description = "Air temperature in Celsius",
                example = "23.5"
        )
        double temperature,


        @Schema(
                description = "Air humidity percentage",
                example = "65.0"
        )
        double airHumidity,


        @Schema(
                description = "Soil humidity percentage",
                example = "40.0"
        )
        double soilHumidity,


        @Schema(
                description = "Light intensity value",
                example = "850.0"
        )
        double illumination,


        @Schema(
                description = "Time when telemetry record was created",
                example = "2026-07-15T10:30:00Z"
        )
        Instant createdAt
) {}