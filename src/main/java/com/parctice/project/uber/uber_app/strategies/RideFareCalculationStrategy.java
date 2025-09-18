package com.parctice.project.uber.uber_app.strategies;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;

public interface RideFareCalculationStrategy {
    double calculateFare(RideRequestDto rideRequestDto);
}
