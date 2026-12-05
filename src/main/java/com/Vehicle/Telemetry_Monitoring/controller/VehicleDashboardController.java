package com.Vehicle.Telemetry_Monitoring.controller;

import com.Vehicle.Telemetry_Monitoring.service.VehicleDashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class VehicleDashboardController {

    private final VehicleDashboardService dashboardService;

    public VehicleDashboardController(
            VehicleDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/alerts")
    public List<String> getDashboardAlerts() {
        return dashboardService.getAllAlerts();
    }
}