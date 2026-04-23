package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Entity.RideRequest;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Exception.RuntimeConflictException;
import com.major2.Pick.PickApp.Repositery.RideRequestRepo;
import com.major2.Pick.PickApp.Service.RideRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RideRequestServiceImple implements RideRequestService {

    @Autowired
    private  RideRequestRepo rideRequestRepo;

    @Override
    public RideRequest getById(Long rideRequestId) {
       return rideRequestRepo.findById(rideRequestId).orElseThrow(()->new ResourceNotFoundException());
    }

    @Override
    public void update(RideRequest rideRequest) {
      rideRequestRepo.save(rideRequest);
    }
}
