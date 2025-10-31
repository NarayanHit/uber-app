package com.parctice.project.uber.uber_app.services.impl;

import com.parctice.project.uber.uber_app.services.DistanceService;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;

@Service
public class DistanceServiceOSRMImpl implements DistanceService {
    @Override
    public double calculateDistance(Point source, Point destination) {
    //TO DO
        // Call the third party api ORSM and will implement the logic to get the distance
        // between source and destination
        return 0;
    }
}
