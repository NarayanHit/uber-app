package com.parctice.project.uber.uber_app.repositories;

import com.parctice.project.uber.uber_app.entities.RideRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RideRequestRepository extends JpaRepository<RideRequest, Long> {
}
