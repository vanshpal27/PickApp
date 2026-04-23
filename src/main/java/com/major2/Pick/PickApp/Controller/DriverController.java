package com.major2.Pick.PickApp.Controller;

import com.major2.Pick.PickApp.Advices.ApiResponse;
import com.major2.Pick.PickApp.Dto.*;
import com.major2.Pick.PickApp.Repositery.DriverRepo;
import com.major2.Pick.PickApp.Service.DriverService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
@RequiredArgsConstructor
@Slf4j
public class DriverController {

    private  final DriverService driverService;

    @PostMapping("/acceptRide/{rideRequestId}")
    public ResponseEntity<ApiResponse<?>> acceptRide(@PathVariable Long rideRequestId)
    {
        return new ResponseEntity<>(new ApiResponse<>(driverService.acceptRide(rideRequestId)),HttpStatus.ACCEPTED);
    }

    @PostMapping("/startRide/{rideId}")
    @Secured("ROLE_DRIVER")
    public ResponseEntity<ApiResponse<?>> startRide(@PathVariable Long rideId, @RequestBody OtpDto otpDTo)
    {
        return new ResponseEntity<>(new ApiResponse<>(driverService.startRide(rideId, otpDTo)),HttpStatus.CREATED);
    }
    @PostMapping("/endRide/{rideId}")
    @Secured("ROLE_DRIVER")
    public ResponseEntity<ApiResponse<?>> endRide(@PathVariable Long rideId)
    {
        return new ResponseEntity<>(new ApiResponse<>(driverService.endRide(rideId)),HttpStatus.ACCEPTED);
    }

    @PostMapping("/cancelRide/{rideId}")
    @Secured("ROLE_DRIVER")
    public  ResponseEntity<RideDto> cancelRide(@PathVariable Long rideId)
    {
        return  new ResponseEntity<>(driverService.cancelRide(rideId),HttpStatus.ACCEPTED);
    }

    @PostMapping("/rateRider")
    @Secured("ROLE_DRIVER")
    public ResponseEntity<RiderDto> rateDriver(@RequestBody RatingDto rating)
    {
        return  new ResponseEntity<>(driverService.rateRider(rating.getRideId(),rating.getRating()),HttpStatus.ACCEPTED);
    }

    @GetMapping("/getMyProfile")
    @Secured("ROLE_DRIVER")
    public ResponseEntity<DriverDto> getMyProfile()
    {
        DriverDto driverDto = driverService.getMyProfile();
        log.info(driverDto.toString());
        return  new ResponseEntity<>(driverDto,HttpStatus.OK);
    }
    @GetMapping("/getAllRides")
    @Secured("ROLE_DRIVER")
    public  ResponseEntity<Page<RideDto>> getAllRides(@RequestParam(defaultValue = "0",required = false)Integer pageNumber, @RequestParam(defaultValue = "5",required = false)Integer pageSize)
    {
        Pageable pageable =PageRequest.of(pageNumber,pageSize);
        return new ResponseEntity<>(driverService.getMyAllPrevRides(pageable),HttpStatus.ACCEPTED);
    }

}
