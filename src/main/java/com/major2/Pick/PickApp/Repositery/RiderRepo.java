package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface RiderRepo extends JpaRepository<Rider,Long> {

    Optional<Rider> findByUser(User user);
}

