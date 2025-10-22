package com.example.parking.domain;

import java.util.*;


public class ParkingLot {
    private final String id;
    private final List<ParkingLevel> levels;


    public ParkingLot(String id, List<ParkingLevel> levels) {
        this.id = Objects.requireNonNull(id);
        this.levels = new ArrayList<>(Objects.requireNonNull(levels));
    }
    public String getId() { return id; }
    public List<ParkingLevel> getLevels() { return Collections.unmodifiableList(levels); }
}
