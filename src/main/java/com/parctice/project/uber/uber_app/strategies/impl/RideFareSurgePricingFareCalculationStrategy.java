package com.parctice.project.uber.uber_app.strategies.impl;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.RideRequest;
import com.parctice.project.uber.uber_app.strategies.RideFareCalculationStrategy;

public class RideFareSurgePricingFareCalculationStrategy implements RideFareCalculationStrategy
{
    @Override
    public double calculateFare(RideRequest rideRequest) {
        return 0;
    }
}
