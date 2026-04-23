package com.major2.Pick.PickApp.Dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Data
public class PointDto {

    private double [] coordinate;
    private String type = "Point";

    public PointDto(double[] coordinate) {
        this.coordinate = coordinate;
    }
}
