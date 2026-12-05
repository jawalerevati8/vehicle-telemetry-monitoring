package com.Vehicle.Telemetry_Monitoring.service;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.repository.VehicleTelemetryRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class VehicleDashboardService {

    private final VehicleTelemetryRepository telemetryRepository;

    public VehicleDashboardService(
            VehicleTelemetryRepository telemetryRepository) {
        this.telemetryRepository = telemetryRepository;
    }

    public List<String> getAllAlerts() {

        Map<String, VehicleTelemetry> latestVehicles = new LinkedHashMap<>();

        List<VehicleTelemetry> data =
                telemetryRepository.findAllByOrderByIdDesc();

        for (VehicleTelemetry vehicle : data) {

            latestVehicles.putIfAbsent(
                    vehicle.getVehicleNumber(), vehicle);
        }

        List<String> alerts = new ArrayList<>();

        for (VehicleTelemetry vehicle : latestVehicles.values()) {

            if (vehicle.getSpeed() > 100) {
                alerts.add(vehicle.getVehicleNumber()
                        + " : HIGH SPEED ALERT");
            }

            if (vehicle.getFuel() < 20) {
                alerts.add(vehicle.getVehicleNumber()
                        + " : LOW FUEL ALERT");
            }

            if (vehicle.getEngineTemperature() > 100) {
                alerts.add(vehicle.getVehicleNumber()
                        + " : HIGH TEMPERATURE ALERT");
            }
        }

        return alerts;
    }
}