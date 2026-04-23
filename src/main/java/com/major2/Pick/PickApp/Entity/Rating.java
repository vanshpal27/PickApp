package com.major2.Pick.PickApp.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private  Ride ride;
    @ManyToOne
    private  Driver driver;
    @ManyToOne
    private  Rider rider;
    private Integer driverRating;
    private Integer riderRating;


}
