package com.Vehicle.Telemetry_Monitoring.controller;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.repository.VehicleTelemetryRepository;
import com.Vehicle.Telemetry_Monitoring.service.VehicleTemperatureAlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temperature-alerts")
public class VehicleTemperatureAlertController {

    private final VehicleTemperatureAlertService temperatureAlertService;
    private final VehicleTelemetryRepository telemetryRepository;

    public VehicleTemperatureAlertController(
            VehicleTemperatureAlertService temperatureAlertService,
            VehicleTelemetryRepository telemetryRepository) {
        this.temperatureAlertService = temperatureAlertService;
        this.telemetryRepository = telemetryRepository;
    }

    @GetMapping
    public List<String> getTemperatureAlerts() {
        return telemetryRepository.findAll()
                .stream()
                .filter(t -> t.getEngineTemperature() > 100)
                .map(t -> t.getVehicleNumber() + " : "
                        + temperatureAlertService.checkTemperatureAlert(t))
                .toList();
    }
}