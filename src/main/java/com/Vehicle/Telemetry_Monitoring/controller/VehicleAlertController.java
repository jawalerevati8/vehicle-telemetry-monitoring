package com.Vehicle.Telemetry_Monitoring.controller;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.repository.VehicleTelemetryRepository;
import com.Vehicle.Telemetry_Monitoring.service.VehicleAlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class VehicleAlertController {

    private final VehicleAlertService alertService;
    private final VehicleTelemetryRepository telemetryRepository;

    public VehicleAlertController(
            VehicleAlertService alertService,
            VehicleTelemetryRepository telemetryRepository) {
        this.alertService = alertService;
        this.telemetryRepository = telemetryRepository;
    }

    @GetMapping
    public List<String> getAlerts() {
        return telemetryRepository.findAll()
                .stream()
                .filter(t -> t.getSpeed() > 100)
                .map(t -> t.getVehicleNumber() + " : "
                        + alertService.checkSpeedAlert(t))
                .toList();
    }
}
