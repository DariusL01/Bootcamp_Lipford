package com.example.vehicleapi.repositories;

import com.example.vehicleapi.entities.Vehicle;
import com.example.vehicleapi.models.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByMakeIgnoreCase(String make);

    List<Vehicle> findByVehicleType(VehicleType vehicleType);

    List<Vehicle> findByMakeIgnoreCaseAndVehicleType(String make, VehicleType vehicleType);
}
