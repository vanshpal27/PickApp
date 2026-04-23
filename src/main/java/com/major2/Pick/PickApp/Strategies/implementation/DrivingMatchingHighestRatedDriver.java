package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.RideRequest;
import com.major2.Pick.PickApp.Repositery.DriverRepo;
import com.major2.Pick.PickApp.Strategies.DrivingMatchingStrategy;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public  class DrivingMatchingHighestRatedDriver implements DrivingMatchingStrategy {

   @Autowired
   private DriverRepo driverRepo;
    @Override
    public List<Driver> findDriver(RideRequest rideRequest) {
        return  driverRepo.FindingHighestRatedDriver(rideRequest.getPickUpLocation());
    }
}
