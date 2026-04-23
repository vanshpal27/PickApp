package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Entity.Enum.RideStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RideDto {
    private Long id;
    // this timing is when driver accepts the request
    private LocalDateTime localDateTime;
    private DriverDto driver;
    private RiderDto rider;
    private PointDto pickUpLocation;
    private PointDto dropOffLocation;
    private PaymentMethod paymentMethods;
    private RideStatus rideStatus;
    private Double fair;
    // when ride started
    private LocalDateTime startedAt;
    // when ride ended
    private LocalDateTime endedAt;
    private  String otp;
}
