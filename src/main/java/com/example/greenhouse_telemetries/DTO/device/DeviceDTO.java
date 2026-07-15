package com.example.greenhouse_telemetries.DTO.device;

import com.example.greenhouse_telemetries.util.enums.DeviceStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Greenhouse device information")
public record DeviceDTO(

        @Schema(
                description = "Device identifier",
                example = "550e8400-e29b-41d4-a716-446655440000"
        )
        UUID id,


        @Schema(
                description = "Current device status",
                example = "ONLINE"
        )
        DeviceStatus status
) {}