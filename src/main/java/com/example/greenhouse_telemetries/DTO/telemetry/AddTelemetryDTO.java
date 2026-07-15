package com.example.greenhouse_telemetries.DTO.telemetry;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Request for adding new device telemetry data")
public record AddTelemetryDTO(

        @Schema(
                description = "Air temperature in Celsius",
                example = "23.5",
                minimum = "-50",
                maximum = "80"
        )
        @NotNull(message = "Temperature is required")
        @DecimalMin(value = "-50")
        @DecimalMax(value = "80")
        Double temperature,


        @Schema(
                description = "Air humidity percentage",
                example = "65.0",
                minimum = "0",
                maximum = "100"
        )
        @NotNull(message = "Air humidity is required")
        @DecimalMin(value = "0")
        @DecimalMax(value = "100")
        Double airHumidity,


        @Schema(
                description = "Soil humidity percentage",
                example = "45.0",
                minimum = "0",
                maximum = "100"
        )
        @NotNull(message = "Soil humidity is required")
        @DecimalMin(value = "0")
        @DecimalMax(value = "100")
        Double soilHumidity,


        @Schema(
                description = "Light intensity",
                example = "900.0",
                minimum = "0"
        )
        @NotNull(message = "Illumination is required")
        @DecimalMin(value = "0")
        Double illumination
) {}