package com.major2.Pick.PickApp.Strategies;

import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.RideRequest;

import java.util.List;

public interface DrivingMatchingStrategy {

    public List<Driver> findDriver(RideRequest rideRequest);
}
