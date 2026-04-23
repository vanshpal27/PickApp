package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Rating;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RatingRepo extends JpaRepository<Rating,Long> {

    // will be get use in finding out average rating of rider
    List<Rating> findByRider(Rider rider);

    // will be get use in finding out average rating of driver
    List<Rating> findByDriver(Driver driver);

    Optional<Rating> findByRide(Ride ride);
}
