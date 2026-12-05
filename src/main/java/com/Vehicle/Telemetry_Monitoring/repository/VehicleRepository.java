package com.Vehicle.Telemetry_Monitoring.repository;

import com.Vehicle.Telemetry_Monitoring.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

}
