package com.Vehicle.Telemetry_Monitoring.repository;

import com.Vehicle.Telemetry_Monitoring.entity.VehicleTelemetry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleTelemetryRepository
        extends JpaRepository<VehicleTelemetry, Long> {

    List<VehicleTelemetry> findAllByOrderByIdDesc();

}