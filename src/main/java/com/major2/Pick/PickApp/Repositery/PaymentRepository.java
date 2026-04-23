package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.Payment;
import com.major2.Pick.PickApp.Entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {


    Optional<Payment>findByRide(Ride ride);
}