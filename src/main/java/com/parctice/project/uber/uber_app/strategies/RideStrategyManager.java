package com.parctice.project.uber.uber_app.strategies;

import com.parctice.project.uber.uber_app.strategies.impl.DriverMatchingHighestRatedDriverStrategy;
import com.parctice.project.uber.uber_app.strategies.impl.DriverMatchingNearestDriverStrategy;
import com.parctice.project.uber.uber_app.strategies.impl.RideFareDefaultFareCalculationStrategy;
import com.parctice.project.uber.uber_app.strategies.impl.RideFareSurgePricingFareCalculationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RideStrategyManager {

   private final DriverMatchingHighestRatedDriverStrategy driverMatchingHighestRatedDriverStrategy;
   private final DriverMatchingNearestDriverStrategy driverMatchingNearestDriverStrategy;
   private final RideFareDefaultFareCalculationStrategy rideFareDefaultFareCalculationStrategy;
   private final RideFareSurgePricingFareCalculationStrategy rideFareSurgePricingFareCalculationStrategy;

   public DriverMatchingStrategy driverMatchingStrategy(double riderRating){
       if(riderRating >= 4.8){
           return driverMatchingHighestRatedDriverStrategy;
       }else{
           return driverMatchingNearestDriverStrategy;
       }
   }

   public RideFareCalculationStrategy rideFareCalculationStrategy(){
         // For simplicity, we can assume surge pricing is active during peak hours (e.g., 5 PM to 7 PM)
         int currentHour = java.time.LocalTime.now().getHour();
         if(currentHour >= 17 && currentHour <= 19){
              return rideFareSurgePricingFareCalculationStrategy;
         }else{
              return rideFareDefaultFareCalculationStrategy;
         }
   }




}
