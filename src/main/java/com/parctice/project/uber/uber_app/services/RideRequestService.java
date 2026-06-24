package com.parctice.project.uber.uber_app.services;

import com.parctice.project.uber.uber_app.entities.RideRequest;

public interface RideRequestService {

    RideRequest findRideRequestById(Long rideRequestId);

    void update(RideRequest rideRequest);
}
