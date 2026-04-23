package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Dto.*;
import com.major2.Pick.PickApp.Entity.*;
import com.major2.Pick.PickApp.Entity.Enum.RideRequestStatus;
import com.major2.Pick.PickApp.Entity.Enum.RideStatus;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Repositery.RideRepo;
import com.major2.Pick.PickApp.Repositery.RideRequestRepo;
import com.major2.Pick.PickApp.Service.PaymentService;
import com.major2.Pick.PickApp.Service.RideService;
import com.major2.Pick.PickApp.Service.RiderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class RideServiceImple implements RideService {

     private  final RideRepo rideRepo;
     private  final RideRequestServiceImple rideRequestServiceImple;
     private  final ModelMapper modelMapper;
     private  final PaymentService paymentService;
    @Override
    public Ride getRideById(Long rideId) {
        return  rideRepo.findById(rideId).orElseThrow(()->new ResourceNotFoundException());
    }

    @Override
    public void matchWithTheDriver(RideRequestDto requestDto) {

    }

    @Override

    public Ride createRide(RideRequest rideRequest, Driver driver) {

        rideRequest.setRiderRequestStatus(RideRequestStatus.CONFIRMED);
        rideRequestServiceImple.update(rideRequest);

        Ride ride = modelMapper.map(rideRequest,Ride.class);
        ride.setRideStatus(RideStatus.CONFIRMED);
        ride.setDriver(driver);
        ride.setOtp(generateOtp());
        ride.setId(null);
        log.info(ride.toString());

        return rideRepo.save(ride);


    }
    public Ride updateRideStatus(Ride ride,RideStatus rideStatus) {
//        ride.setStartedAt(LocalDateTime.now());
        ride.setRideStatus(rideStatus);
        return  rideRepo.save(ride);

    }

    @Override
    public Page<Ride> getAllRidesOfRider(Rider rider, Pageable pageable) {
        System.out.println("Hey i came till here ");
        // get all rides where the provided rider is present in ride
        Page<Ride> page = rideRepo.findByRider(rider,pageable);
        log.info(page.toString());
        return   page;
    }

    @Override
    public Page<Ride> getAllRidesOfDriver(Driver driver, Pageable pageable) {
        // get all rides where the provided driver is present in ride
        return rideRepo.findByDriver(driver,pageable);
    }

    public String generateOtp()
    {
        Random random = new Random();
        int opt = random.nextInt(1000);
        return String.format("%04d",opt);
    }
}
