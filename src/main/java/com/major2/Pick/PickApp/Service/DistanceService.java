package com.major2.Pick.PickApp.Service;

import org.locationtech.jts.geom.Point;

public interface DistanceService {
    Double calculateDistance(Point source, Point destination);

}
