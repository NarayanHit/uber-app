package com.parctice.project.uber.uber_app.dto;

import com.parctice.project.uber.uber_app.entities.Driver;
import com.parctice.project.uber.uber_app.entities.Rider;
import com.parctice.project.uber.uber_app.entities.enums.PaymentMethod;
import com.parctice.project.uber.uber_app.entities.enums.RideStatus;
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
public class RideDto {

    private Long id;

    private Point pickUpLocation;

    private Point dropOffLocation;

    private LocalDateTime createdTime;

    private RiderDto rider;

    private DriverDto driver;

    private String otp;

    private PaymentMethod paymentMethod;

    private RideStatus rideStatus;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Double fare;

}
