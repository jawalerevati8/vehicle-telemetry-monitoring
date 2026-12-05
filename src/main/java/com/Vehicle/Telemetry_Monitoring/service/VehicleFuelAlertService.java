package com.Vehicle.Telemetry_Monitoring.service;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import org.springframework.stereotype.Service;

@Service
public class VehicleFuelAlertService {

    public String checkFuelAlert(VehicleTelemetry telemetry) {

        if (telemetry.getFuel() < 20) {
            return "LOW FUEL ALERT";
        } else {
            return "FUEL NORMAL";
        }
    }
}
