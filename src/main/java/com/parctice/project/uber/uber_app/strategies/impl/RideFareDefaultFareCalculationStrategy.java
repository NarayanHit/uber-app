package com.parctice.project.uber.uber_app.strategies.impl;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.RideRequest;
import com.parctice.project.uber.uber_app.services.DistanceService;
import com.parctice.project.uber.uber_app.strategies.RideFareCalculationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class RideFareDefaultFareCalculationStrategy implements RideFareCalculationStrategy {

    private final DistanceService distanceService;

    @Override
    public double calculateFare(RideRequest rideRequest) {
        double distance = distanceService.calculateDistance(rideRequest.getPickUpLocation(),
                rideRequest.getDropOffLocation());
        return  (distance*RIDE_FARE_MULTIPLIER);
    }
}
