package com.parctice.project.uber.uber_app.services;

import org.locationtech.jts.geom.Point;

public interface DistanceService {


    double calculateDistance(Point source, Point destination);
}
