package com.example.parking.strategy;

import com.example.parking.domain.*;
import java.util.Optional;


public interface AllocationStrategy {
    Optional<ParkingSpot> allocate(ParkingLot lot, Vehicle vehicle);
    void release(ParkingLot lot, String spotId);
}