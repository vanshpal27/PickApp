package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Entity.Rider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepo extends JpaRepository<Ride,Long> {
    Page<Ride> findByRider(Rider rider, Pageable pageable);

    Page<Ride> findByDriver(Driver driver, Pageable pageable);
}
