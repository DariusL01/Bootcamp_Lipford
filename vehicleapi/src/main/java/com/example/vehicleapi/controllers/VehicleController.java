package com.example.vehicleapi.controllers;

import com.example.vehicleapi.entities.Vehicle;
import com.example.vehicleapi.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.vehicleapi.dto.VehiclePatchRequest;
import com.example.vehicleapi.dto.VehicleSearch;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;

    //GET /api/vehicles?make=honda&vehicleType=CAR
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(VehicleSearch search) {
        return new ResponseEntity<>(vehicleService.getAllVehicles(search), HttpStatus.OK);
    }

    //GET /api/vehicles/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        var vehicle = vehicleService.getVehicleById(id);

        if (vehicle.isPresent()) {
            return new ResponseEntity<>(vehicle.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    //POST /api/vehicles
    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody @Valid Vehicle newVehicle) {
        Vehicle vehicle = vehicleService.create(newVehicle);
        return new ResponseEntity<>(vehicle, HttpStatus.CREATED);
    }

    //PUT /api/vehicles/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@RequestBody @Valid Vehicle updateVehicle, @PathVariable Long id) {
        Vehicle updatedVehicle = vehicleService.update(id, updateVehicle);

        if (updatedVehicle == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(updatedVehicle, HttpStatus.OK);
        }
    }

    //PATCH /api/vehicles/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<Vehicle> patchVehicle(@RequestBody VehiclePatchRequest patch, @PathVariable Long id) {
        Vehicle patchedVehicle = vehicleService.patch(id, patch);

        if (patchedVehicle == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(patchedVehicle, HttpStatus.OK);
        }
    }

    //DELETE /api/vehicles/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        boolean deleteSuccessful = vehicleService.delete(id);

        if (deleteSuccessful) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}