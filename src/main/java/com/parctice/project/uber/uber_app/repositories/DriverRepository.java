package com.parctice.project.uber.uber_app.repositories;

import com.parctice.project.uber.uber_app.entities.Driver;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

// ST_Distance(point1,point2), ST_DWithin(currentLocation of driver ,pickupLocation of rider, distance) are PostGIS functions for geospatial queries
// This query finds the 10 nearest available drivers within a 10 km radius of the pickup location
// and orders them by distance


@Repository
public interface DriverRepository extends JpaRepository<Driver,Long> {

    @Query("SELECT d.*, ST_Distance(d.currentLocation, :pickUpLocation) AS distance " +
           "FROM drivers AS d " +
           "WHERE d.available = true AND ST_DWithin(d.currentLocation, :pickUpLocation, 10000) " +
           "ORDER BY distance " +
           "LIMIT 10"
   )
    List<Driver> findTenNearestDrivers(Point pickUpLocation);

//    @Query("SELECT d.rating FROM Driver d ORDER BY d.rating DESC LIMIT 10")
//    List<Driver> findTenHighestRatedDrivers(double rating);

}
