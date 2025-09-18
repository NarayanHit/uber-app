package com.parctice.project.uber.uber_app.repositories;

import com.parctice.project.uber.uber_app.entities.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride,Long> {
}
