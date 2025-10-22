package com.example.parking.strategy;

import com.example.parking.domain.*;

import java.util.*;
import java.util.stream.Collectors;


public class NearestSpotStrategy implements AllocationStrategy {


    private static boolean fits(VehicleType vt, SpotType st) {
        return switch (vt) {
            case MOTORCYCLE -> true; // fits anywhere
            case CAR ->
                    st == SpotType.COMPACT || st == SpotType.LARGE || st == SpotType.ELECTRIC || st == SpotType.HANDICAPPED;
            case TRUCK -> st == SpotType.LARGE; // trucks only large
        };
    }


    @Override
    public Optional<ParkingSpot> allocate(ParkingLot lot, Vehicle vehicle) {
        return lot.getLevels().stream()
                .flatMap(l -> l.getSpots().stream())
                .filter(ParkingSpot::isAvailable)
                .filter(s -> fits(vehicle.getType(), ((ParkingSpot) s).getType()))
                .sorted() // relies on ParkingSpot#compareTo (id order)
                .findFirst()
                .map(s ->
                {
                    s.occupy();
                    return s;
                });
    }


    @Override
    public void release(ParkingLot lot, String spotId) {
        for (ParkingLevel level : lot.getLevels()) {
            for (ParkingSpot s : level.getSpots()) {
                if (s.getId().equals(spotId)) {
                    s.release();
                    return;
                }
            }
        }
    }
}