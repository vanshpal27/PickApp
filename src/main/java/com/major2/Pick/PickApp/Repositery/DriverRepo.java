package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.RideRequest;
import com.major2.Pick.PickApp.Entity.Rider;
import com.major2.Pick.PickApp.Entity.User;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.*;
import java.util.List;
import java.util.Optional;

public interface  DriverRepo extends JpaRepository<Driver,Long> {

    Optional<Driver> findByUser(User user);
    @Query(value = "select d.*, ST_Distance_Sphere(d.current_location, :pickUpLocation) as Distance " +
            "from driver d " +
            "where d.available = true and ST_Distance_Sphere(d.current_location, :pickUpLocation) <= 1000 " +
            "Order By Distance Limit 10",
            nativeQuery = true)
    List<Driver> FindingNearestDriverTop10(Point pickUpLocation);

    @Query(value = "select d.* " +
            "from driver d " +
            "where d.available = true " +
            "and ST_Distance_Sphere(d.current_location, :pickUpLocation) <= 1500 " +
            "order by d.rating desc " +
            "limit 10",
            nativeQuery = true)
    List<Driver> FindingHighestRatedDriver(Point pickUpLocation);


}
