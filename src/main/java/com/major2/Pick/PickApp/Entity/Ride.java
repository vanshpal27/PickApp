package com.major2.Pick.PickApp.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Entity.Enum.RideStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Point;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(indexes ={
        @Index(name = "idx_ride_driver",columnList = "driver_id"),
        @Index(name = "idx_ride_rider",columnList = "rider_id")
})
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // this timing is when driver accepts the request
    @CreationTimestamp
    private LocalDateTime localDateTime;
    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private Driver driver;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rider_id")
    private Rider rider;

//    @Column(columnDefinition = "geometry(Point, 4326)")
    @Column(columnDefinition = "POINT SRID 4326")
    private Point pickUpLocation;
    @Column(columnDefinition = "POINT SRID 4326")
    private Point dropOffLocation;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethods;
    @Enumerated(EnumType.STRING)
    private RideStatus rideStatus;
    private Double fair;
    // when ride started
    private LocalDateTime startedAt;
    // when ride ended
    private LocalDateTime endedAt;
    private String otp;
}