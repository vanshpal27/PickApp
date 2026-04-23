package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Strategies.DrivingMatchingStrategy;
import com.major2.Pick.PickApp.Strategies.RideFareCalculationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
@RequiredArgsConstructor
public class StrategyManager {

    private final DrivingMatchingHighestRatedDriver drivingMatchingHighestRatedDriver;
    private final DrivingMatchingNearestDriver drivingMatchingNearestDriver;
    private final RideFareDefaultCalculationStrategy rideFareDefaultCalculationStrategy;
    private final RideFareSurgePricingCalculation fareSurgePricingCalculation;

    public DrivingMatchingStrategy drivingMatchingStrategy(Double rating)
    {
        if(rating>=4.8)
        {
            return drivingMatchingHighestRatedDriver;
        }
        else {
            return  drivingMatchingNearestDriver;
        }
    }
    public RideFareCalculationStrategy rideFareCalculationStrategy()
    {
        LocalTime localTime = LocalTime.of(18,0);
        LocalTime localTime1 = LocalTime.of(21,0);
        LocalTime localTime2 = LocalTime.now();
        if(localTime2.isAfter(localTime)&&localTime2.isBefore(localTime1))
        {
            return  fareSurgePricingCalculation;
        }
        else{
            return rideFareDefaultCalculationStrategy;
        }
    }

}
