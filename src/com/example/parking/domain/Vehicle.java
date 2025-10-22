package com.example.parking.domain;

import java.util.Objects;


public class Vehicle {
    private final String licensePlate;
    private final VehicleType type;


    public Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = Objects.requireNonNull(licensePlate);
        this.type = Objects.requireNonNull(type);
    }
    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
}