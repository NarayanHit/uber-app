package com.parctice.project.uber.uber_app.services.impl;

import com.parctice.project.uber.uber_app.entities.RideRequest;
import com.parctice.project.uber.uber_app.exceptions.ResourceNotFoundException;
import com.parctice.project.uber.uber_app.repositories.RideRequestRepository;
import com.parctice.project.uber.uber_app.services.RideRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RideRequestServiceImpl implements RideRequestService {

    private final RideRequestRepository rideRequestRepository;
    @Override
    public RideRequest findRideRequestById(Long rideRequestId) {
        return rideRequestRepository.findById(rideRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Ride request not found with id: " + rideRequestId));
    }
    @Override
    public void update(RideRequest rideRequest) {
             rideRequestRepository.findById(rideRequest.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Ride request not found with id: " + rideRequest.getId()));
        rideRequestRepository.save(rideRequest);
    }
}
