package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Dto.DriverDto;
import com.major2.Pick.PickApp.Dto.RatingDto;
import com.major2.Pick.PickApp.Dto.RideDto;
import com.major2.Pick.PickApp.Dto.RiderDto;
import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Rating;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Entity.Rider;
import com.major2.Pick.PickApp.Exception.RuntimeConflictException;
import com.major2.Pick.PickApp.Repositery.DriverRepo;
import com.major2.Pick.PickApp.Repositery.RatingRepo;
import com.major2.Pick.PickApp.Repositery.RideRepo;
import com.major2.Pick.PickApp.Repositery.RiderRepo;
import com.major2.Pick.PickApp.Service.RatingService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RatingServiceImple implements RatingService {

    private final RatingRepo ratingRepo;
    private final RiderRepo riderRepo;
    private final DriverRepo driverRepo;
    private  final ModelMapper mapper;
    @Override
    public DriverDto rateDriver(Ride ride, Integer rating) {
        // This is individual rating setting in Rating Entity
        Rating rating1 = ratingRepo
                .findByRide(ride)
                .orElseThrow(()-> new RuntimeException("No rating exists with this ride id : " + ride.getDriver()));
        if(rating1.getDriverRating()!=null)
        {
            throw new RuntimeConflictException("Driver is already rated");
        }
        rating1.setDriverRating(rating);
        ratingRepo.save(rating1);
        // Taking out the average of rating from different Rating Entities which belongs to  driver and storing in driver rating field
        Driver driver = driverRepo.findById(ride.getDriver().getId()).orElseThrow(()-> new RuntimeException("Ride not belongs to the driver with id : " + ride.getDriver().getId()));
        Double driverRating = ratingRepo.findByDriver(driver)
                .stream().mapToDouble(Rating::getDriverRating)
                .average().orElse(0.0);
        driver.setRating(driverRating);
        return mapper.map(driverRepo.save(driver), DriverDto.class);

    }

    @Override
    public RiderDto rateRider(Ride ride, Integer rating) {
        // This is individual rating setting in Rating Entity
        Rating rating1 = ratingRepo
                .findByRide(ride)
                .orElseThrow(()-> new RuntimeException("No rating exists with this ride id : " + ride.getRider()));

        if(rating1.getRiderRating()!=null)
        {
            throw new RuntimeConflictException("Rider is already rated");
        }
        rating1.setRiderRating(rating);

        ratingRepo.save(rating1);
        // Taking out the average of rating from different Rating Entities which belongs to  rider and storing in rider rating field
        Rider rider = riderRepo.findById(ride.getRider().getId()).orElseThrow(()-> new RuntimeException("Ride not belongs to the driver with id : " + ride.getDriver().getId()));
        Double riderRating = ratingRepo.findByRider(rider)
                .stream().mapToDouble(Rating::getRiderRating)
                .average().orElse(0.0);
        rider.setRating(riderRating);
        return mapper.map(riderRepo.save(rider), RiderDto.class);
    }

    @Override
    public void createRating(Ride ride) {
            Rating rating = Rating.builder()
                    .driver(ride.getDriver())
                    .rider(ride.getRider())
                    .ride(ride)
                    .build();
            ratingRepo.save(rating);
    }

}
