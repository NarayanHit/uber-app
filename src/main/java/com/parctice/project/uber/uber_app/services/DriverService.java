package com.parctice.project.uber.uber_app.services;

import com.parctice.project.uber.uber_app.dto.DriverDto;
import com.parctice.project.uber.uber_app.dto.RideDto;
import com.parctice.project.uber.uber_app.dto.RiderDto;
import com.parctice.project.uber.uber_app.entities.Driver;

import java.util.List;

public interface DriverService {

  RideDto acceptRide(Long rideRequestId);

  RideDto cancelRide(Long rideId);

  RideDto startRide(Long rideId, String otp);

  RideDto endRide(Long rideId);

  RiderDto rateRider(Long rideId, Integer rating);

  DriverDto getMyProfile();

  List<RideDto> getAllMyRides();

  Driver getCurrentDriver();
}
