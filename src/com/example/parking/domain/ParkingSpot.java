package com.example.parking.domain;

import java.util.Objects;


public class ParkingSpot implements Comparable<ParkingSpot> {
    private final String id; // e.g. L1-C-15
    private final SpotType type;
    private boolean available = true;


    public ParkingSpot(String id, SpotType type) {
        this.id = Objects.requireNonNull(id);
        this.type = Objects.requireNonNull(type);
    }

    public String getId() {
        return id;
    }

    public SpotType getType() {
        return type;
    }

    public boolean isAvailable() {
        return available;
    }

    public void occupy() {
        this.available = false;
    }

    public void release() {
        this.available = true;
    }


    @Override
    public int compareTo(ParkingSpot o) {
// for a simple "nearest" behavior sort lexicographically by id
        return this.id.compareTo(o.id);
    }
}