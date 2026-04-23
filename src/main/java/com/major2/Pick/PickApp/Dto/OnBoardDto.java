package com.major2.Pick.PickApp.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.Point;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OnBoardDto {
    private String vehicleId;
    private PointDto currentLocation;

}
