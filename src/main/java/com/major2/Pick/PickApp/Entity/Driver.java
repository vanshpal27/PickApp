package com.major2.Pick.PickApp.Entity;

import jakarta.persistence.*;
import lombok.*;
import net.minidev.json.annotate.JsonIgnore;
import org.locationtech.jts.geom.Point;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// indexes are basically like primary key and unique key variable stores differently in indexes like this we can also any property index to make our operation fast
@Table(indexes =
        {
                // this  helps in giving one more unique name to the column, All read and write operation becomes fast
                @Index(name = "idx_driver_vehicle",columnList = "vehicle_id")
        })
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id")
    private  User user;
    private Double rating;
    private  Boolean available;
      @Column(columnDefinition = "POINT SRID 4326") //this is for mysql
//    @Column(columnDefinition = "geometry(Point,4326)")
    private Point currentLocation;

    private  String vehicleId;
}
