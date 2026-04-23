package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Dto.OtpDto;
import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Entity.*;
import com.major2.Pick.PickApp.Entity.Enum.RideRequestStatus;
import com.major2.Pick.PickApp.Entity.Enum.RideStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface RideService {

    Ride getRideById(Long rideId);

    void matchWithTheDriver(RideRequestDto requestDto);
    // Rider we will get from the rideRequest because Rider have one to many realtion with RideRequest
    Ride createRide(RideRequest rideRequest, Driver driver);
    Ride updateRideStatus(Ride ride, RideStatus rideStatus);
    Page<Ride> getAllRidesOfRider(Rider rider, Pageable Pageable);
    Page<Ride> getAllRidesOfDriver(Driver driver,Pageable pageable);


}
