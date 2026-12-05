package com.Vehicle.Telemetry_Monitoring.controller;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.repository.VehicleTelemetryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
public class VehicleStatusController {

    private final VehicleTelemetryRepository telemetryRepository;

    public VehicleStatusController(
            VehicleTelemetryRepository telemetryRepository) {
        this.telemetryRepository = telemetryRepository;
    }

    @GetMapping("/vehicles")
    public List<VehicleTelemetry> getVehicleStatus() {

        Map<String, VehicleTelemetry> latestVehicles =
                new LinkedHashMap<>();

        List<VehicleTelemetry> data =
                telemetryRepository.findAllByOrderByIdDesc();

        for (VehicleTelemetry vehicle : data) {
            latestVehicles.putIfAbsent(
                    vehicle.getVehicleNumber(), vehicle);
        }

        return new ArrayList<>(latestVehicles.values());
    }
}
