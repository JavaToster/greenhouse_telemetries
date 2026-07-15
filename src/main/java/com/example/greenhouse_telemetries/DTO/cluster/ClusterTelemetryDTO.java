package com.example.greenhouse_telemetries.DTO.cluster;

import com.example.greenhouse_telemetries.DTO.telemetry.DeviceTelemetryDTO;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.UUID;

@Schema(description = "Telemetry data of all devices in a cluster")
public record ClusterTelemetryDTO(

        @Schema(
                description = "Cluster identifier",
                example = "550e8400-e29b-41d4-a716-446655440000"
        )
        UUID clusterId,


        @Schema(
                description = "Devices belonging to cluster with their telemetry"
        )
        List<DeviceTelemetryDTO> devices
) {}