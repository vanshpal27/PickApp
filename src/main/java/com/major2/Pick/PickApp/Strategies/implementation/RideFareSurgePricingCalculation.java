package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Entity.RideRequest;
import com.major2.Pick.PickApp.Service.Implementation.DistanceServiceOrmImple;
import com.major2.Pick.PickApp.Strategies.RideFareCalculationStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RideFareSurgePricingCalculation implements RideFareCalculationStrategy {

    @Autowired
    private DistanceServiceOrmImple distanceServiceOrmImple;

    // surge means any climatic condition rain,night,hot summer
    private static final Double surgeFair = 2.0;

    @Override
    public Double calculateFare(RideRequest rideRequest) {
        Double distance = distanceServiceOrmImple.calculateDistance(rideRequest.getPickUpLocation(),rideRequest.getDropOffLocation());
        return distance*RIDE_FARE_PER_KM*surgeFair;
    }
}