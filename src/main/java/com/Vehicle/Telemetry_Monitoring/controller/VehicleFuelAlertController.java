package com.Vehicle.Telemetry_Monitoring.controller;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.repository.VehicleTelemetryRepository;
import com.Vehicle.Telemetry_Monitoring.service.VehicleFuelAlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fuel-alerts")
public class VehicleFuelAlertController {

    private final VehicleFuelAlertService fuelAlertService;
    private final VehicleTelemetryRepository telemetryRepository;

    public VehicleFuelAlertController(
            VehicleFuelAlertService fuelAlertService,
            VehicleTelemetryRepository telemetryRepository) {
        this.fuelAlertService = fuelAlertService;
        this.telemetryRepository = telemetryRepository;
    }

    @GetMapping
    public List<String> getFuelAlerts() {
        return telemetryRepository.findAll()
                .stream()
                .filter(t -> t.getFuel() < 20)
                .map(t -> t.getVehicleNumber() + " : "
                        + fuelAlertService.checkFuelAlert(t))
                .toList();
    }
}
