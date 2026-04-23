package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Entity.Rider;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RatingDto {

    private Long rideId;
    private Integer rating;
}
