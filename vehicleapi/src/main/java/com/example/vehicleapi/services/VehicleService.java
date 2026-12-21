package com.example.vehicleapi.services;

import com.example.vehicleapi.entities.Vehicle;
import com.example.vehicleapi.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.vehicleapi.dto.VehiclePatchRequest;
import com.example.vehicleapi.dto.VehicleSearch;
import com.example.vehicleapi.mappers.VehicleMapper;
import com.example.vehicleapi.models.VehicleType;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;

    // Handles no filters, one filter, or both
    public List<Vehicle> getAllVehicles(VehicleSearch search) {
        String make = search.make();
        VehicleType type = search.vehicleType();

        // Treat an empty ?make= the same as no make filter
        boolean hasMake = make != null && !make.isBlank();
        boolean hasType = type != null;

        if (hasMake && hasType) {
            return vehicleRepository.findByMakeIgnoreCaseAndVehicleType(make, type);
        } else if (hasMake) {
            return vehicleRepository.findByMakeIgnoreCase(make);
        } else if (hasType) {
            return vehicleRepository.findByVehicleType(type);
        } else {
            return vehicleRepository.findAll();
        }
    }

    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }

    public boolean delete(Long id) {
        var vehicleToDelete = vehicleRepository.findById(id);

        if (vehicleToDelete.isEmpty()) {
            return false;
        }

        vehicleRepository.delete(vehicleToDelete.get());
        return true;
    }

    public Vehicle create(Vehicle vehicle) {
        vehicle.setId(null); //make sure the database generates the id
        return vehicleRepository.save(vehicle);
    }

    public Vehicle update(Long id, Vehicle vehicle) {
        Optional<Vehicle> existing = vehicleRepository.findById(id);

        if (existing.isEmpty()) {
            return null;
        }

        Vehicle vehicleToUpdate = existing.get();

        vehicleToUpdate.setVin(vehicle.getVin());
        vehicleToUpdate.setYear(vehicle.getYear());
        vehicleToUpdate.setMake(vehicle.getMake());
        vehicleToUpdate.setModel(vehicle.getModel());
        vehicleToUpdate.setColor(vehicle.getColor());
        vehicleToUpdate.setVehicleType(vehicle.getVehicleType());
        vehicleToUpdate.setOdometer(vehicle.getOdometer());
        vehicleToUpdate.setPrice(vehicle.getPrice());

        return vehicleRepository.save(vehicleToUpdate);
    }

    public Vehicle patch(Long id, VehiclePatchRequest patch) {
        Optional<Vehicle> existing = vehicleRepository.findById(id);

        if (existing.isEmpty()) {
            return null;
        }

        Vehicle vehicleToPatch = existing.get();
        VehicleMapper.applyPatch(vehicleToPatch, patch);

        return vehicleRepository.save(vehicleToPatch);
    }
}