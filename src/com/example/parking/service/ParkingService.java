package com.example.parking.service;

import com.example.parking.domain.*;
import com.example.parking.pricing.PricingPolicy;
import com.example.parking.strategy.AllocationStrategy;


import java.math.BigDecimal;
import java.time.*;
import java.util.*;


public class ParkingService {
    private final ParkingLot lot;
    private final AllocationStrategy allocator;
    private final PricingPolicy pricing;


    // in-memory storage (could be replaced with a repository)
    private final Map<String, Ticket> openTickets = new HashMap<>();


    public ParkingService(ParkingLot lot, AllocationStrategy allocator, PricingPolicy pricing) {
        this.lot = Objects.requireNonNull(lot);
        this.allocator = Objects.requireNonNull(allocator);
        this.pricing = Objects.requireNonNull(pricing);
    }


    public Optional<Ticket> enter(Vehicle vehicle) {
        return allocator.allocate(lot, vehicle).map(spot -> {
            Ticket t = new Ticket(spot.getId(), vehicle.getLicensePlate());
            openTickets.put(t.getId(), t);
            return t;
        });
    }


    public Optional<BigDecimal> exit(String ticketId, Instant exitAt) {
        Ticket t = openTickets.remove(ticketId);
        if (t == null) return Optional.empty();
        allocator.release(lot, t.getSpotId());
        Duration d = Duration.between(t.getEntryTime(), exitAt);
        BigDecimal fee = pricing.price(d);
        t.close(exitAt, fee);
        return Optional.of(fee);
    }


    public int availableSpots() {
        return lot.getLevels()
                .stream()
                .mapToInt(l -> (int) l.getSpots().stream().filter(ParkingSpot::isAvailable).count())
                .sum();
    }
}