package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Entity.RideRequest;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;

public interface RideRequestService {

    RideRequest getById(Long rideRequestId) ;
    void update(RideRequest rideRequest);
}
