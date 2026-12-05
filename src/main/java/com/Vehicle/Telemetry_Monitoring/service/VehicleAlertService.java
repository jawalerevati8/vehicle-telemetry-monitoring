package com.Vehicle.Telemetry_Monitoring.service;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import org.springframework.stereotype.Service;

@Service
public class VehicleAlertService {

    public String checkSpeedAlert(VehicleTelemetry telemetry) {

        if (telemetry.getSpeed() > 100) {
            return "HIGH SPEED ALERT";
        } else {
            return "NORMAL";
        }
    }
}
