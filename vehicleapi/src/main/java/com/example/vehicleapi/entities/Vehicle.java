package com.example.vehicleapi.entities;

import com.example.vehicleapi.models.VehicleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "VIN is required")
    @Size(min = 17, max = 17, message = "VIN must be exactly 17 characters")
    @Column(nullable = false, length = 17)
    private String vin;

    @Min(value = 1900, message = "Year must be 1900 or later")
    @Column(nullable = false)
    private int year;

    @NotBlank(message = "Make is required")
    @Column(nullable = false, length = 50)
    private String make;

    @NotBlank(message = "Model is required")
    @Column(nullable = false, length = 50)
    private String model;

    @NotBlank(message = "Color is required")
    @Column(nullable = false, length = 30)
    private String color;

    @NotNull(message = "Vehicle type is required")
    @Enumerated(EnumType.STRING) //stores "SUV" instead of 2
    @Column(nullable = false, length = 20)
    private VehicleType vehicleType;

    @PositiveOrZero(message = "Odometer cannot be negative")
    @Column(nullable = false)
    private int odometer;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", message = "Price cannot be negative")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;
}