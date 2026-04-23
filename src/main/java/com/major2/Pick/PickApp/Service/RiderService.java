package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Dto.DriverDto;
import com.major2.Pick.PickApp.Dto.RideDto;
import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Dto.RiderDto;
import com.major2.Pick.PickApp.Entity.Rider;
import com.major2.Pick.PickApp.Entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface RiderService {
    RideRequestDto requestRide(RideRequestDto rideRequestDto);
    RideDto cancelRide(Long rideId);
    DriverDto rateDriver(Long rideId,Integer rating);
    RiderDto getMyProfile();
    Page<RideDto> getAllMyPrevRide(Pageable pageable);
    Rider createRider(User user);
    Rider getCurrentRider();
}
