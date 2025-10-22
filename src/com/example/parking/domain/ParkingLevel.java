package com.example.parking.domain;

import java.util.*;


public class ParkingLevel {
    private final String levelId; // e.g. L1
    private final List<ParkingSpot> spots;


    public ParkingLevel(String levelId, List<ParkingSpot> spots) {
        this.levelId = Objects.requireNonNull(levelId, "levelId cannot be null");
        this.spots = List.copyOf(Objects.requireNonNull(spots, "spots cannot be null"));
    }
    public String getLevelId() { return levelId; }
    public List<ParkingSpot> getSpots() { return Collections.unmodifiableList(spots); }
}
