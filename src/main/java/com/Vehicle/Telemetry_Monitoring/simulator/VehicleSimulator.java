package com.Vehicle.Telemetry_Monitoring.simulator;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import com.Vehicle.Telemetry_Monitoring.service.VehicleTelemetryService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class VehicleSimulator {

    private final VehicleTelemetryService telemetryService;
    private final Random random = new Random();

    private final String[] vehicles = {
            "MH12AB1234",
            "MH14CD5678",
            "MH15EF9012",
            "MH12GH3456",
            "MH14JK7890"
    };

    public VehicleSimulator(VehicleTelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @Scheduled(fixedRate = 5000)
    public void simulateVehicleData() {

        for (String vehicleNumber : vehicles) {

            VehicleTelemetry telemetry = new VehicleTelemetry();

            telemetry.setVehicleNumber(vehicleNumber);
            telemetry.setSpeed(40 + random.nextDouble() * 80);
            telemetry.setFuel(20 + random.nextDouble() * 80);
            telemetry.setEngineTemperature(70 + random.nextDouble() * 40);
            telemetry.setLatitude(18.5204 + random.nextDouble() * 0.01);
            telemetry.setLongitude(73.8567 + random.nextDouble() * 0.01);

            telemetryService.saveTelemetry(telemetry);

            System.out.println("Telemetry Saved: " + vehicleNumber);
        }
    }
}