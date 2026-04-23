package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Entity.RideRequest;
import com.major2.Pick.PickApp.Service.Implementation.DistanceServiceOrmImple;
import com.major2.Pick.PickApp.Strategies.RideFareCalculationStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RideFareDefaultCalculationStrategy implements RideFareCalculationStrategy {

    @Autowired
    DistanceServiceOrmImple distanceServiceOrmImple;
    @Override
    public Double calculateFare(RideRequest rideRequest) {
        // we have to find the distance first ;
        Double distance  = distanceServiceOrmImple.calculateDistance(rideRequest.getPickUpLocation(),rideRequest.getDropOffLocation());
        return distance*RIDE_FARE_PER_KM;

    }
}
