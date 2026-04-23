package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.RideRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRequestRepo extends JpaRepository<RideRequest,Long> {
}
