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

    @Query(value = "SELECT d.*, ST_Distance(d.current_location, :pickUpLocation) AS distance " +
           "FROM driver d " +
           "WHERE d.available = true AND ST_DWithin(d.current_location, :pickUpLocation, 10000) " +
           "ORDER BY distance " +
           "LIMIT 10", nativeQuery = true)
    List<Driver> findTenNearestDrivers(Point pickUpLocation);

    @Query(value = "SELECT d.* "
    + "FROM driver d "+
    "WHERE d.available = true AND ST_DWithin(d.current_location, :pickUpLocation, 15000) "+
    "ORDER BY d.rating desc " +
    "LIMIT 10 ", nativeQuery = true)
    List<Driver> findTenNearbyTopRatedDrivers(Point pickUpLocation);

}
