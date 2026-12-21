package com.example.vehicleapi.dto;

import com.example.vehicleapi.models.VehicleType;

import java.math.BigDecimal;

// Integer instead of int, so a field the client left out arrives as null
public record VehiclePatchRequest(
        String vin,
        Integer year,
        String make,
        String model,
        String color,
        VehicleType vehicleType,
        Integer odometer,
        BigDecimal price
) {
}