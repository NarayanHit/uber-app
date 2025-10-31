package com.parctice.project.uber.uber_app.dto;

import com.parctice.project.uber.uber_app.entities.Rider;
import com.parctice.project.uber.uber_app.entities.enums.PaymentMethod;
import com.parctice.project.uber.uber_app.entities.enums.RideRequestStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestDto {

    private Long id;

    // these 3 parameters are mandatory field which we are passing through request body
    private PointDto pickUpLocation;
    private PointDto dropOffLocation;
    private PaymentMethod paymentMethod;

    private LocalDateTime requestedTime;

    private RideRequestStatus rideRequestStatus;

    private RiderDto rider;
}
