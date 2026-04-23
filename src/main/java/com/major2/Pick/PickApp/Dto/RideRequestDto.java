package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Entity.Enum.RideRequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RideRequestDto {
    private Long id;
    private LocalDateTime localDateTime;
    private RiderDto rider;
    private PointDto pickUpLocation;
    private PointDto dropOffLocation;
    private PaymentMethod paymentMethods;
    private RideRequestStatus riderRequestStatus;
    private Double fair;
}
