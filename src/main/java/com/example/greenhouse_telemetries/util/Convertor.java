package com.example.greenhouse_telemetries.util;

import com.example.greenhouse_telemetries.DTO.telemetry.TelemetryDTO;
import com.example.greenhouse_telemetries.models.Telemetry;
import org.springframework.stereotype.Component;

@Component
public class Convertor {
    public TelemetryDTO convertToTelemetryDTO(Telemetry telemetry){
        return new TelemetryDTO(
                telemetry.getId(),
                telemetry.getDeviceId(),
                telemetry.getTemperature(),
                telemetry.getAirHumidity(),
                telemetry.getSoilHumidity(),
                telemetry.getIllumination(),
                telemetry.getCreatedAt()
        );
    }
}
