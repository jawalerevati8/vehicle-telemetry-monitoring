package com.Vehicle.Telemetry_Monitoring.service;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.repository.VehicleTelemetryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleTelemetryService {

    private final VehicleTelemetryRepository telemetryRepository;

    public VehicleTelemetryService(VehicleTelemetryRepository telemetryRepository) {
        this.telemetryRepository = telemetryRepository;
    }

    public VehicleTelemetry saveTelemetry(VehicleTelemetry telemetry) {
        return telemetryRepository.save(telemetry);
    }

    public List<VehicleTelemetry> getAllTelemetry() {
        return telemetryRepository.findAll();
    }
}