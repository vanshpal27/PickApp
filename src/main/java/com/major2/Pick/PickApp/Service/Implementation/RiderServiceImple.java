package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Dto.DriverDto;
import com.major2.Pick.PickApp.Dto.RideDto;
import com.major2.Pick.PickApp.Dto.RideRequestDto;
import com.major2.Pick.PickApp.Dto.RiderDto;
import com.major2.Pick.PickApp.Entity.*;
import com.major2.Pick.PickApp.Entity.Enum.RideRequestStatus;
import com.major2.Pick.PickApp.Entity.Enum.RideStatus;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Repositery.RideRepo;
import com.major2.Pick.PickApp.Repositery.RideRequestRepo;
import com.major2.Pick.PickApp.Repositery.RiderRepo;
import com.major2.Pick.PickApp.Service.DriverService;
import com.major2.Pick.PickApp.Service.RatingService;
import com.major2.Pick.PickApp.Service.RideService;
import com.major2.Pick.PickApp.Service.RiderService;
import com.major2.Pick.PickApp.Strategies.implementation.StrategyManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public  class RiderServiceImple implements RiderService {
    @Autowired
    private  RiderRepo riderRepo;
    @Autowired
    private ModelMapper mapper;

    @Autowired
    private RideRequestRepo rideRequestRepo;
    @Autowired
    private StrategyManager strategyManager;

    private final  RideService rideService;

    private  final DriverService driverService;

    private  final RideRepo rideRepo;

    private final RatingService ratingService;

    private  final  EmailServiceImple emailServiceImple;


    private static final Logger logger = LoggerFactory.getLogger(RiderServiceImple.class);
    @Override
    @Transactional
    public RideRequestDto requestRide(RideRequestDto rideRequestDto) {
        System.out.println("hey i not came here");
    RideRequest rideRequest = mapper.map(rideRequestDto,RideRequest.class);
    log.info(rideRequest.toString());
    rideRequest.setRider(getCurrentRider());
    System.out.println(getCurrentRider());
    rideRequest.setRiderRequestStatus(RideRequestStatus.PENDING);
    System.out.println("hey i not came here");
    Double fair  = strategyManager.rideFareCalculationStrategy().calculateFare(rideRequest);
    rideRequest.setFair(fair);

    rideRequest = rideRequestRepo.save(rideRequest);
    List<Driver> list = strategyManager.drivingMatchingStrategy(getCurrentRider().getRating()).findDriver(rideRequest);
    // TODO send notification to all driver which are inside the list for ride request

//        for (Driver driver : list) {
//            if (driver.getUser() != null && driver.getUser().getEmail() != null) {
//                emailServiceImple.sendEmail(
//                        driver.getUser().getEmail(),
//                        "Hey pilot there is rider with name " + getCurrentRider().getUser().getName()
//                                + " have ride request with id " + rideRequest.getId(),
//                        "Check out Ride Request"
//                );
//            }
//        }

    return  mapper.map(rideRequest,RideRequestDto.class);

    }

    @Override
    public RideDto cancelRide(Long rideId) {
        Ride ride =  rideService.getRideById(rideId);
        Rider rider = getCurrentRider();
        if(!rider.equals(ride.getRider()))
        {
            throw  new RuntimeException("Ride not belongs to the rider with : "+ rideId);
        }
        if(!ride.getRideStatus().equals(RideStatus.CONFIRMED))
        {
            throw new RuntimeException("The ride cannot be canceled because the status is : "+ride.getRideStatus());
        }
        Driver driver = ride.getDriver();
        driverService.setAvailability(driver.getId(),true);

       ride.setEndedAt(LocalDateTime.now());
        return mapper.map(rideService.updateRideStatus(ride,RideStatus.CANCELED),RideDto.class);

    }

    @Override
    public DriverDto rateDriver(Long rideId, Integer rating) {
        Ride ride = rideRepo.findById(rideId).orElseThrow(()-> new ResourceNotFoundException("Driver not belongs to this ride"));
        if(!getCurrentRider().equals(ride.getRider()))
        {
            throw  new RuntimeException("Rider not belongs to the ride with id : "+ ride.getId());
        }
        if(!ride.getRideStatus().equals(RideStatus.ENDED))
        {
            throw new RuntimeException("The ride is not yet ended");
        }
        return  ratingService.rateDriver(ride,rating);

    }

    @Override
    public RiderDto getMyProfile() {

     Rider rider = getCurrentRider();
     return  mapper.map(rider,RiderDto.class);
    }

    @Override
    public Page<RideDto> getAllMyPrevRide(Pageable pageable) {
        Rider rider = getCurrentRider();
        return rideService.getAllRidesOfRider(rider,  pageable).map((element) -> mapper.map(element, RideDto.class));
    }

    @Override
    public Rider createRider(User user) {
      Rider rider  = Rider.builder().user(user).rating(0.0).build();

      return riderRepo.save(rider);
    }

    @Override
    public Rider getCurrentRider() {
        User user =(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return  riderRepo.findByUser(user).orElseThrow(()->new ResourceNotFoundException("Rider not found with this user Id : " + user.getId()));
    }
}
