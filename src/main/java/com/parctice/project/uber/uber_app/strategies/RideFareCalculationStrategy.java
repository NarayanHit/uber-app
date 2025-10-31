package com.parctice.project.uber.uber_app.strategies;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.RideRequest;

public interface RideFareCalculationStrategy {
     double RIDE_FARE_MULTIPLIER= 10.0;

    double calculateFare(RideRequest rideRequest);
}
