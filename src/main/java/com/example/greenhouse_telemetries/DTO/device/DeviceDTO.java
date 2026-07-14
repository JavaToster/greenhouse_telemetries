package com.example.greenhouse_telemetries.DTO.device;

import com.example.greenhouse_telemetries.util.enums.DeviceStatus;

import java.util.UUID;

public record DeviceDTO(
        UUID id,
        DeviceStatus status
) {}
