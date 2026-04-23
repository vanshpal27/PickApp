package com.major2.Pick.PickApp.Strategies;

import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Entity.RideRequest;

public interface RideFareCalculationStrategy {

     static  final Double RIDE_FARE_PER_KM = 10.0;
    public  Double calculateFare(RideRequest rideRequest);
}
