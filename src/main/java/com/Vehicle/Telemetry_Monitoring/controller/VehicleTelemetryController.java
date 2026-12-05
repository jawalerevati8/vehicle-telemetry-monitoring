package com.Vehicle.Telemetry_Monitoring.controller;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.service.VehicleTelemetryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
public class VehicleTelemetryController {

    private final VehicleTelemetryService telemetryService;

    public VehicleTelemetryController(VehicleTelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @PostMapping
    public VehicleTelemetry addTelemetry(@RequestBody VehicleTelemetry telemetry) {
        return telemetryService.saveTelemetry(telemetry);
    }

    @GetMapping
    public List<VehicleTelemetry> getAllTelemetry() {
        return telemetryService.getAllTelemetry();
    }
}