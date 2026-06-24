package com.parctice.project.uber.uber_app.services.impl;

import com.parctice.project.uber.uber_app.dto.OSRMResponseDTO;
import com.parctice.project.uber.uber_app.services.DistanceService;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DistanceServiceOSRMImpl implements DistanceService {

    private static final String OSRM_BASE_URL = "http://router.project-osrm.org/route/v1/driving/";
    @Override
    public double calculateDistance(Point source, Point destination) {
         String uri =  source.getX() + "," + source.getY() + ";" + destination.getX() + "," + destination.getY();
       try{
           OSRMResponseDTO responseDTO= RestClient.builder()
                   .baseUrl(OSRM_BASE_URL)
                   .build()
                   .get()
                   .uri(uri)
                   .retrieve()
                   .body(OSRMResponseDTO.class);

           if (responseDTO == null ||
                   responseDTO.getRoutes() == null ||
                   responseDTO.getRoutes().isEmpty()) {

               throw new RuntimeException("Invalid response from OSRM API");
           }

           return responseDTO.getRoutes().get(0).getDistance()/1000.0; // Convert meters to kilometers
       }catch (Exception e){
              throw new RuntimeException("Error getting distance from OSRM API: " + e.getMessage());
         }

    }

}
