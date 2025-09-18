package com.parctice.project.uber.uber_app.services;

import com.parctice.project.uber.uber_app.dto.DriverDto;
import com.parctice.project.uber.uber_app.dto.RideDto;
import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.dto.RiderDto;

import java.util.List;

public interface RiderService {

     RideRequestDto requestRide( RideRequestDto rideRequestDto);

     RiderDto cancelRide(Long rideId);

     DriverDto rateDriver(Long rideId, Integer rating);

     RideDto getMyProfile();

     List<RideDto> getAllMyRides();
}
