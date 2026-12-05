package com.Vehicle.Telemetry_Monitoring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TelemetryMonitoringApplication {

	public static void main(String[] args) {

		SpringApplication.run(TelemetryMonitoringApplication.class, args);

	}
}