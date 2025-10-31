package com.parctice.project.uber.uber_app.strategies.impl;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.Driver;
import com.parctice.project.uber.uber_app.entities.RideRequest;
import com.parctice.project.uber.uber_app.repositories.DriverRepository;
import com.parctice.project.uber.uber_app.strategies.DriverMatchingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class DriverMatchingNearestDriverStrategy implements DriverMatchingStrategy {

    private final DriverRepository driverRepository;

    @Override
    public List<Driver> findMatchingDrivers(RideRequest rideRequest) {

        return driverRepository.findTenNearestDrivers(rideRequest.getPickUpLocation());
    }
}
