package com.bookingCab.service;

import org.springframework.stereotype.Service;

@Service
public class FareCalculationService {

    private static final double BASE_FARE_MINI = 50.0;
    private static final double PER_KM_RATE_MINI = 10.0;
    private static final double PER_MIN_RATE_MINI = 1.0;

    private static final double BASE_FARE_SEDAN = 70.0;
    private static final double PER_KM_RATE_SEDAN = 13.0;
    private static final double PER_MIN_RATE_SEDAN = 1.5;

    private static final double BASE_FARE_SUV = 85.0;
    private static final double PER_KM_RATE_SUV = 18.0;
    private static final double PER_MIN_RATE_SUV = 2.0;

    public double calculateFare(String cabType, double distanceKm, double timeMinutes, double surgeMultiplier) {
        double baseFare, perKmRate, perMinRate;

        switch (cabType.toLowerCase()) {
            case "standard":
                baseFare = BASE_FARE_SEDAN;
                perKmRate = PER_KM_RATE_SEDAN;
                perMinRate = PER_MIN_RATE_SEDAN;
                break;
            case "lux":
                baseFare = BASE_FARE_SUV;
                perKmRate = PER_KM_RATE_SUV;
                perMinRate = PER_MIN_RATE_SUV;
                break;
            case "cheap":
            default:
                baseFare = BASE_FARE_MINI;
                perKmRate = PER_KM_RATE_MINI;
                perMinRate = PER_MIN_RATE_MINI;
        }

        double fare = baseFare + (distanceKm * perKmRate) + (timeMinutes * perMinRate);
        fare *= surgeMultiplier;
        return Math.round(fare * 100.0) / 100.0;
    }
}

