package com.major2.Pick.PickApp.Controller;

import com.major2.Pick.PickApp.Dto.*;
import com.major2.Pick.PickApp.Service.RiderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.method.P;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/rider")
@Slf4j
public class RiderController {


    private final RiderService riderService;

    @Autowired
    private ModelMapper mapper;


    @PostMapping("/requestRide")
    public ResponseEntity<RideRequestDto> requestRide(@RequestBody RideRequestDto rideRequestDto)
    {
//        log.info(rideRequestDto.toString());
        System.out.println("hhh");
        RideRequestDto requestDto = riderService.requestRide(rideRequestDto);
        log.info(requestDto.toString());
        System.out.println(requestDto.getRider());
        return  new ResponseEntity<>(requestDto, HttpStatus.CREATED);
    }

    @PostMapping("/cancelRide/{rideId}")
    @Secured("ROLE_RIDER")
    public  ResponseEntity<RideDto> cancelRide(@PathVariable Long rideId)
    {
        return  new ResponseEntity<>(riderService.cancelRide(rideId),HttpStatus.ACCEPTED);
    }

    @PostMapping("/rateDriver")
    @Secured("ROLE_RIDER")
    public ResponseEntity<DriverDto> rateDriver(@RequestBody RatingDto rating)
    {
        return  new ResponseEntity<>(riderService.rateDriver(rating.getRideId(),rating.getRating()),HttpStatus.ACCEPTED);
    }

    @GetMapping("/getMyProfile")
    @Secured("ROLE_RIDER")
    public ResponseEntity<RiderDto> getMyProfile()
    {
        return  new ResponseEntity<>(riderService.getMyProfile(),HttpStatus.OK);
    }
    @GetMapping("/getAllRides")
    @Secured("ROLE_RIDER")
    public  ResponseEntity<Page<RideDto>> getAllRides(@RequestParam(defaultValue = "0",required = false)Integer pageNumber,@RequestParam(defaultValue = "5",required = false)Integer pageSize)
    {
        Pageable pageable =PageRequest.of(pageNumber,pageSize);
        return new ResponseEntity<>(riderService.getAllMyPrevRide(pageable),HttpStatus.ACCEPTED);
    }

}
