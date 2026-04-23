package com.major2.Pick.PickApp.Utils;

import com.major2.Pick.PickApp.Dto.PointDto;
import org.locationtech.jts.geom.*;
import org.springframework.stereotype.Service;

@Service
public class GeometryUtils {

    public static Point createPoint(PointDto pointDto)

    {
        GeometryFactory geometryFactory = new GeometryFactory(new PrecisionModel(),4326);

                                              // this longitude
       Coordinate coordinate = new Coordinate(pointDto.getCoordinate()[0],
               pointDto.getCoordinate()[1]);
               // this is latitude
       return geometryFactory.createPoint(coordinate);
    }
}
