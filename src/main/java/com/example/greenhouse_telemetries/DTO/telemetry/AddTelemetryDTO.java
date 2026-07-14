package com.example.greenhouse_telemetries.DTO.telemetry;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record AddTelemetryDTO(
        @NotNull(message = "Temperature is required")
        @DecimalMin(value = "-50", message = "Temperature must be at least -50")
        @DecimalMax(value = "80", message = "Temperature must be at most 80")
        Double temperature,

        @NotNull(message = "Air humidity is required")
        @DecimalMin(value = "0", message = "Air humidity must be between 0 and 100")
        @DecimalMax(value = "100", message = "Air humidity must be between 0 and 100")
        Double airHumidity,

        @NotNull(message = "Soil humidity is required")
        @DecimalMin(value = "0", message = "Soil humidity must be between 0 and 100")
        @DecimalMax(value = "100", message = "Soil humidity must be between 0 and 100")
        Double soilHumidity,

        @NotNull(message = "Illumination is required")
        @DecimalMin(value = "0", message = "Illumination must be at least 0")
        Double illumination
) {}
