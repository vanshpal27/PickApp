package com.major2.Pick.PickApp.Entity;

import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Entity.Enum.RideRequestStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(indexes =
        {
                @Index(name = "idx_ride_request_rider",columnList = "rider_id")
        })
public class RideRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreationTimestamp
    private LocalDateTime localDateTime;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn( name ="rider_id")
    private Rider rider;
    @Column(columnDefinition = "POINT SRID 4326")
    private Point pickUpLocation;
//    @Column(columnDefinition = "POINT SRID 4326") this is for Mysql
    @Column(columnDefinition = "POINT SRID 4326")
    private Point dropOffLocation;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethods;
    @Enumerated(EnumType.STRING)
    private RideRequestStatus riderRequestStatus;
    private  Double fair;

}
