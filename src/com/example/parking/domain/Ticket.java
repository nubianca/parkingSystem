package com.example.parking.domain;

import java.math.BigDecimal;
import java.time.*;
import java.util.Objects;
import java.util.UUID;


public class Ticket {
    private final String id = UUID.randomUUID().toString();
    private final String spotId;
    private final String licensePlate;
    private final Instant entryTime = Instant.now();
    private Instant exitTime; // nullable until exit
    private BigDecimal fee; // set at exit


    public Ticket(String spotId, String licensePlate) {
        this.spotId = Objects.requireNonNull(spotId);
        this.licensePlate = Objects.requireNonNull(licensePlate);
    }

    public String getId() {
        return id;
    }

    public String getSpotId() {
        return spotId;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public Instant getEntryTime() {
        return entryTime;
    }

    public Instant getExitTime() {
        return exitTime;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void close(Instant exitTime, BigDecimal fee) {
        this.exitTime = exitTime;
        this.fee = fee;
    }
}