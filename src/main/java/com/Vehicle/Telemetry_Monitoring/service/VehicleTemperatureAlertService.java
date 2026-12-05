package com.Vehicle.Telemetry_Monitoring.service;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import org.springframework.stereotype.Service;

@Service
public class VehicleTemperatureAlertService {

    public String checkTemperatureAlert(VehicleTelemetry telemetry) {

        if (telemetry.getEngineTemperature() > 100) {
            return "HIGH TEMPERATURE ALERT";
        } else {
            return "TEMPERATURE NORMAL";
        }
    }
}