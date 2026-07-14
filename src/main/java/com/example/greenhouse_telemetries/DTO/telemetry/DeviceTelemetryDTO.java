package com.example.greenhouse_telemetries.DTO.telemetry;

import java.util.List;
import java.util.UUID;

public record DeviceTelemetryDTO(
        UUID deviceId,
        List<TelemetryDTO> telemetries
) {}
