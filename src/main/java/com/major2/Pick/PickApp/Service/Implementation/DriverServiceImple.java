package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Dto.*;
import com.major2.Pick.PickApp.Entity.*;
import com.major2.Pick.PickApp.Entity.Enum.RideRequestStatus;
import com.major2.Pick.PickApp.Entity.Enum.RideStatus;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Repositery.DriverRepo;
import com.major2.Pick.PickApp.Repositery.RideRepo;
import com.major2.Pick.PickApp.Service.DriverService;
import com.major2.Pick.PickApp.Service.RatingService;
import com.major2.Pick.PickApp.Service.RideService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class DriverServiceImple implements DriverService {

    private  final RideRequestServiceImple rideRequestServiceImple;

    private final DriverRepo driverRepo;

    private final RideService rideService;

    private  final ModelMapper modelMapper;

    private final  PaymentServiceImple paymentServiceImple;

    private final RideRepo rideRepo;

    private  final RatingService ratingService;
    @Override

    public RideDto acceptRide(Long rideRequestId) {
       RideRequest rideRequest = rideRequestServiceImple.getById(rideRequestId);
       if(!rideRequest.getRiderRequestStatus().equals(RideRequestStatus.PENDING))
       {
           throw  new RuntimeException("Ride request cannot be accepted because the status is "+rideRequest.getRiderRequestStatus());
       }

       Driver currentDriver = getDriver();
       System.out.println(currentDriver.getId());

       if(!currentDriver.getAvailable())
       {
           throw  new RuntimeException("Driver cannot accept the ride due to unavailability");
       }

        // driver related
       setAvailability(currentDriver.getId(),false);

       Ride ride =  rideService.createRide(rideRequest,currentDriver);

       log.info(ride.toString());
       return  modelMapper.map(ride,RideDto.class);

    }

    @Override
    public RideDto cancelRide(Long rideId) {
        Ride ride = rideService.getRideById(rideId);
        Driver driver = getDriver();
        if(!driver.equals(driver))
        {
            throw  new RuntimeException("The driver not belongs to this ride");
        }
        if(!ride.getRideStatus().equals(RideStatus.CONFIRMED))
        {
            throw new RuntimeException("The ride cannot be canceled because the status is : "+ride.getRideStatus());
        }
        // driver related

        setAvailability(driver.getId(),true);

        return  modelMapper.map(rideService.updateRideStatus(ride,RideStatus.CANCELED),RideDto.class);
    }

    @Override
    public RideDto startRide(Long rideId, OtpDto otpDto) {
        Ride ride = rideService.getRideById(rideId);
        Driver driver = getDriver();
          // checking the current driver owns the ride or not or ride driver equal to current driver which we got through authentication;
        if(!ride.getDriver().equals(driver))
        {
            throw new ResourceNotFoundException("Ride cannot be start because driver have not accepted the ride");
        }

        if(!ride.getRideStatus().equals(RideStatus.CONFIRMED))
        {
            throw new RuntimeException("Ride status is not confirmed hence cannot start the ride");
        }
        
        if(!ride.getOtp().equals(otpDto.getOtp()))
        {
            throw  new RuntimeException("Invalid Otp");
        }
        setAvailability(driver.getId(),false);
        ride.setStartedAt(LocalDateTime.now());
        Ride ride1 = rideService.updateRideStatus(ride,RideStatus.ONGOING);
        // we are here creating out the payment and rating

        paymentServiceImple.createPayment(ride1);
        ratingService.createRating(ride1);
        return  modelMapper.map(ride1, RideDto.class);

    }

    @Override
    public RideDto endRide(Long rideId) {

        Ride ride = rideService.getRideById(rideId);
        Driver driver = getDriver();

        if(!ride.getDriver().equals(driver))
        {
            throw new ResourceNotFoundException("Ride cannot be end because driver is not owns this ride");
        }

        if(!ride.getRideStatus().equals(RideStatus.ONGOING))
        {
            throw new RuntimeException("Ride status is not ONGOING hence cannot end the ride");
        }


        ride.setEndedAt(LocalDateTime.now());
        // driver related
        setAvailability(driver.getId(),true);
        paymentServiceImple.processPayment(ride);

        return  modelMapper.map(rideService.updateRideStatus(ride,RideStatus.ENDED), RideDto.class);

    }

    @Override
    public RiderDto rateRider(Long rideId, Integer rating) {
        Ride ride = rideRepo.findById(rideId).orElseThrow(()->new ResourceNotFoundException("Ride not belongs to current rider"));
        Driver currentDriver = getDriver();
        if(!currentDriver.equals(ride.getDriver()))
        {
            throw  new RuntimeException("Driver not belongs to the ride with id : "+ ride.getId());
        }
        if(!ride.getRideStatus().equals(RideStatus.ENDED))
        {
            throw new RuntimeException("The ride is not yet ended");
        }


        return   modelMapper.map(ratingService.rateRider(ride,rating),RiderDto.class);
    }

    @Override
    public DriverDto getMyProfile() {
        Driver currentDriver = getDriver();
        log.info(currentDriver.toString());
        return  modelMapper.map(currentDriver, DriverDto.class);
    }

    @Override
    public Page<RideDto> getMyAllPrevRides(Pageable pageable) {
        Driver driver = getDriver();
        return  rideService.getAllRidesOfDriver(driver, pageable).map((element) -> modelMapper.map(element, RideDto.class));
    }

    @Override
    public Driver setAvailability(Long driverId, Boolean availability) {
        Driver driver = driverRepo.findById(driverId).orElseThrow(()-> new ResourceNotFoundException());
        driver.setAvailable(availability);
     return driverRepo.save(driver);
    }

    public Driver getDriver()
    {
        User user =(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return  driverRepo.findByUser(user).orElseThrow(()->new ResourceNotFoundException("Driver not found with this user Id : " + user.getId()));
    }

    public  Driver createDriver(Driver driver)
    {
        return driverRepo.save(driver);
    }
}