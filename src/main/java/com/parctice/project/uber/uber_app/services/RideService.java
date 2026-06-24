package com.parctice.project.uber.uber_app.services;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.Driver;
import com.parctice.project.uber.uber_app.entities.Ride;
import com.parctice.project.uber.uber_app.entities.RideRequest;
import com.parctice.project.uber.uber_app.entities.enums.RideStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public interface RideService {

    Ride getRideById(Long rideId);

    void matchWithDrivers(RideRequestDto rideRequestDto);

    Ride createNewRide(RideRequest rideRequest, Driver driver);

    Ride updateRideStatus(Ride ride, RideStatus rideStatus);

    Page<Ride> getAllRidesOfRider(Long riderId, PageRequest pageRequest);

    Page<Ride> getAllRidesOfDriver(Long driverId, PageRequest pageRequest);
}
