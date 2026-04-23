package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Dto.DriverDto;
import com.major2.Pick.PickApp.Dto.OtpDto;
import com.major2.Pick.PickApp.Dto.RideDto;
import com.major2.Pick.PickApp.Dto.RiderDto;
import com.major2.Pick.PickApp.Entity.Driver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface DriverService {
    RideDto acceptRide(Long rideRequestId);
   RideDto cancelRide(Long rideId);
   RideDto startRide(Long rideId, OtpDto otpDto);
   RideDto endRide(Long rideId);
   RiderDto rateRider(Long rideId,Integer rating);
   DriverDto getMyProfile();
   Page<RideDto> getMyAllPrevRides(Pageable pageable);

   Driver setAvailability(Long driverId,Boolean availability);


}
