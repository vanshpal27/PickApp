package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Point;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverDto {


    private Long id;
    private Double rating;
    private Boolean available;
    private PointDto currentLocation;
    private String vehicleId;
}
