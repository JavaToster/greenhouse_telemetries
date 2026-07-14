package com.example.greenhouse_telemetries.controllers;

import com.example.greenhouse_telemetries.DTO.cluster.ClusterTelemetryDTO;
import com.example.greenhouse_telemetries.DTO.telemetry.AddTelemetryDTO;
import com.example.greenhouse_telemetries.security.principals.DevicePrincipal;
import com.example.greenhouse_telemetries.security.principals.UserPrincipal;
import com.example.greenhouse_telemetries.services.TelemetryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/telemetries")
@Validated
@Tag(name = "Telemetries", description = "Endpoints for ingesting and querying greenhouse device telemetry")
@SecurityRequirement(name = "bearerAuth")
public class TelemetryController {
    private final TelemetryService telemetryService;

    @PostMapping
    @PreAuthorize("hasRole('DEVICE')")
    @Operation(summary = "Add telemetry reading for a device")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Telemetry added successfully")
    })
    public ResponseEntity<Void> add(@AuthenticationPrincipal DevicePrincipal principal, @Valid @RequestBody AddTelemetryDTO dto) {
        log.debug("Received request to add telemetry from device id={}", principal.deviceId());
        telemetryService.add(dto, principal.deviceId());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/clusters/{clusterId}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN') and principal instanceof T(com.example.greenhouse_telemetries.security.principals.UserPrincipal)")
    @Operation(summary = "Get telemetry history for a cluster")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cluster telemetry returned successfully")
    })
    public ResponseEntity<ClusterTelemetryDTO> getClusterTelemetries(
            @PathVariable("clusterId") UUID clusterId,
            @RequestParam(name = "limit", defaultValue = "50")
            @Max(value = 200, message = "size must not exceed 200")
            @Min(value = 1, message = "size must be greater than 0") int limit
    ) {
        log.debug("Received request to fetch telemetry for cluster id={} with limit={}", clusterId, limit);
        ClusterTelemetryDTO telemetry = telemetryService.findByCluster(clusterId, limit);
        return ResponseEntity.ok(telemetry);
    }
}