package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Service.DistanceService;
import lombok.Data;
import lombok.Setter;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class DistanceServiceOrmImple implements DistanceService {
   // this is an implementation for fetching out the distance from third party api which is orsm
    private static final String OSRM_API_URL = "http://router.project-osrm.org/route/v1/driving/";
    @Override
    public Double calculateDistance(Point source, Point destination) {

        try {
            String uri = source.getX() + "," + source.getY() + ";" + destination.getX() + "," + destination.getY();
            // from the orsm_api we are going get output as object  which will defined by  List of Differentobject  as property of object and array will be defined as routes
            // inside Differentobject there is one of property distance which will fetch;
            // object{
            // list<Differentobject> routes;
            // }
            // Differentobject
           // {
            // Double distance;
            //}
            OSRMResponseDto osrmResponseDto = RestClient.builder()
                    .baseUrl(OSRM_API_URL)
                    .build()
                    .get()
                    .uri(uri) // this is basically adding of longitude and latitude to the  OSRM_API_URL through source and destination
                    .retrieve()
                    .body(OSRMResponseDto.class);

            return osrmResponseDto.getRoutes().get(0).getDistance() / 1000.0;
        } catch (Exception e) {
            throw new RuntimeException("Error in getting data from OSRM " + e.getMessage() );
        }

    }


}
// object as output of orsm_api
@Data
 class  OSRMResponseDto
{
    List<OSRMRoute> routes;
}

// field of object
@Data
class OSRMRoute
{
 Double distance;
}
