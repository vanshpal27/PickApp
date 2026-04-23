package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Dto.DriverDto;
import com.major2.Pick.PickApp.Dto.RatingDto;
import com.major2.Pick.PickApp.Dto.RiderDto;
import com.major2.Pick.PickApp.Entity.Ride;

public interface RatingService {

    DriverDto rateDriver(Ride ride, Integer rating);
    RiderDto rateRider(Ride ride,Integer rating);

    void createRating(Ride ride);
}
