package com.parctice.project.uber.uber_app.services;

import com.parctice.project.uber.uber_app.dto.DriverDto;
import com.parctice.project.uber.uber_app.dto.RideDto;
import com.parctice.project.uber.uber_app.dto.RiderDto;

import java.util.List;

public interface DriverService {

  RideDto acceptRide(Long rideId);

  RideDto cancelRide(Long rideId);

  RideDto startRide(Long rideId);

  RideDto endRide(Long rideId);

  RiderDto rateRider(Long rideId, Integer rating);

  DriverDto getMyProfile();

  List<RideDto> getAllMyRides();
}
