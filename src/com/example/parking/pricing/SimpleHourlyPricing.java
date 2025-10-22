package com.example.parking.pricing;

import java.math.*;
import java.time.*;


public class SimpleHourlyPricing implements PricingPolicy {

    private final BigDecimal hourlyRate; // e.g. 5.00


    public SimpleHourlyPricing(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }


    @Override
    public BigDecimal price(Duration duration) {
        long minutes = Math.max(1, duration.toMinutes());
        BigDecimal hours = new BigDecimal(minutes).divide(new BigDecimal(60), 2, RoundingMode.CEILING);
        return hours.multiply(hourlyRate).setScale(2, RoundingMode.CEILING);
    }
}