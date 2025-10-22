package com.example.parking;

import com.example.parking.domain.*;
import com.example.parking.pricing.*;
import com.example.parking.service.ParkingService;
import com.example.parking.strategy.*;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;


public class Main {
    public static void main(String[] args) throws InterruptedException {

        // Build a tiny lot: 1 level, a few spots
        List<ParkingSpot> spots = List.of(
                new ParkingSpot("L1-C-01", SpotType.COMPACT),
                new ParkingSpot("L1-C-02", SpotType.COMPACT),
                new ParkingSpot("L1-L-01", SpotType.LARGE),
                new ParkingSpot("L1-E-01", SpotType.ELECTRIC)
        );
        ParkingLevel level = new ParkingLevel("L1", spots);
        ParkingLot lot = new ParkingLot("LOT-1", List.of(level));


        ParkingService service = new ParkingService(
                lot,
                new NearestSpotStrategy(),
                new SimpleHourlyPricing(new BigDecimal("5.00"))
        );


        System.out.println("Available spots: " + service.availableSpots());


        Ticket t1 = service.enter(new Vehicle("B-99-ABC", VehicleType.CAR))
                .orElseThrow(() -> new RuntimeException("No spot!"));
        System.out.println("Ticket: " + t1.getId() + " Spot: " + t1.getSpotId());


// simulate some time passing
        Thread.sleep(1000);


        BigDecimal fee = service.exit(t1.getId(), Instant.now()).orElseThrow();
        System.out.println("Fee: " + fee);
        System.out.println("Available spots: " + service.availableSpots());
    }
}