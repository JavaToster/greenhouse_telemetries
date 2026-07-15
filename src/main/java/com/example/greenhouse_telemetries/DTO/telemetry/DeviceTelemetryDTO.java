package com.example.greenhouse_telemetries.DTO.telemetry;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.UUID;

@Schema(description = "Telemetry history of a specific device")
public record DeviceTelemetryDTO(

        @Schema(
                description = "Device identifier",
                example = "550e8400-e29b-41d4-a716-446655440000"
        )
        UUID deviceId,


        @Schema(
                description = "List of telemetry records collected from device"
        )
        List<TelemetryDTO> telemetries
) {}