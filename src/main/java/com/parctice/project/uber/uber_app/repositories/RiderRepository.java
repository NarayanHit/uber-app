package com.parctice.project.uber.uber_app.repositories;

import com.parctice.project.uber.uber_app.entities.Rider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiderRepository extends JpaRepository<Rider, Long> {
}
