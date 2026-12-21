package com.example.vehicleapi.mappers;

import com.example.vehicleapi.dto.VehiclePatchRequest;
import com.example.vehicleapi.entities.Vehicle;

public class VehicleMapper {

    // Only copy what was sent
    public static void applyPatch(Vehicle vehicle, VehiclePatchRequest patch) {
        if (patch.vin() != null) vehicle.setVin(patch.vin());
        if (patch.year() != null) vehicle.setYear(patch.year());
        if (patch.make() != null) vehicle.setMake(patch.make());
        if (patch.model() != null) vehicle.setModel(patch.model());
        if (patch.color() != null) vehicle.setColor(patch.color());
        if (patch.vehicleType() != null) vehicle.setVehicleType(patch.vehicleType());
        if (patch.odometer() != null) vehicle.setOdometer(patch.odometer());
        if (patch.price() != null) vehicle.setPrice(patch.price());
    }
}