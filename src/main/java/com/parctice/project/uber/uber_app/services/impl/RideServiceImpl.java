package com.parctice.project.uber.uber_app.services.impl;

import com.parctice.project.uber.uber_app.dto.RideRequestDto;
import com.parctice.project.uber.uber_app.entities.Driver;
import com.parctice.project.uber.uber_app.entities.Ride;
import com.parctice.project.uber.uber_app.entities.RideRequest;
import com.parctice.project.uber.uber_app.entities.enums.RideRequestStatus;
import com.parctice.project.uber.uber_app.entities.enums.RideStatus;
import com.parctice.project.uber.uber_app.repositories.RideRepository;
import com.parctice.project.uber.uber_app.services.RideRequestService;
import com.parctice.project.uber.uber_app.services.RideService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {

    private final RideRepository rideRepository;
    private final RideRequestService rideRequestService;
    private final ModelMapper modelMapper;

    @Override
    public Ride getRideById(Long rideId) {
        return null;
    }

    @Override
    public void matchWithDrivers(RideRequestDto rideRequestDto) {

    }

    @Override
    public Ride createNewRide(RideRequest rideRequest, Driver driver) {
           rideRequest.setRideRequestStatus((RideRequestStatus.CONFIRMED));

           Ride ride=modelMapper.map(rideRequest, Ride.class);
           ride.setRideStatus(RideStatus.CONFIRMED);
           ride.setDriver(driver);
           ride.setId(null);
           ride.setOtp(generateRandomOTP());
           rideRequestService.update(rideRequest);
          return rideRepository.save(ride);
    }

    @Override
    public Ride updateRideStatus(Ride ride, RideStatus rideStatus) {

        ride.setRideStatus(rideStatus);
        return rideRepository.save(ride);

    }

    @Override
    public Page<Ride> getAllRidesOfRider(Long riderId, PageRequest pageRequest) {
        return null;
    }

    @Override
    public Page<Ride> getAllRidesOfDriver(Long driverId, PageRequest pageRequest) {
        return null;
    }

    private String generateRandomOTP(){
        Random random = new Random();
        int otp = 100000 + random.nextInt(10000);// Generates a random from 0 to 9999
        return String.format("%04d", otp);
    }
}


