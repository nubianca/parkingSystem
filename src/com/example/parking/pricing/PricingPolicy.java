package com.example.parking.pricing;

import java.math.BigDecimal;
import java.time.Duration;


public interface PricingPolicy {
    BigDecimal price(Duration duration);
}