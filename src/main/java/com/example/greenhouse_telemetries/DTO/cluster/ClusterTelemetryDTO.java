package com.example.greenhouse_telemetries.DTO.cluster;

import com.example.greenhouse_telemetries.DTO.telemetry.DeviceTelemetryDTO;

import java.util.List;
import java.util.UUID;

public record ClusterTelemetryDTO(
        UUID clusterId,
        List<DeviceTelemetryDTO> devices
) {}
