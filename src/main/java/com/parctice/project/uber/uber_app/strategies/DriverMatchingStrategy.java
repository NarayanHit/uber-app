package com.parctice.project.uber.uber_app.strategies;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.Driver;

import java.util.List;

public interface DriverMatchingStrategy {

    List<Driver> findMatchingDriver(RideRequestDto rideRequestDto);

}
