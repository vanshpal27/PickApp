package com.major2.Pick.PickApp.Service.Implementation;

import ch.qos.logback.core.model.Model;
import com.major2.Pick.PickApp.Dto.*;
import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Enum.Role;
import com.major2.Pick.PickApp.Entity.Rider;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Exception.RuntimeConflictException;
import com.major2.Pick.PickApp.Repositery.DriverRepo;
import com.major2.Pick.PickApp.Repositery.UserRepo;
import com.major2.Pick.PickApp.Security.JwtHelper;
import com.major2.Pick.PickApp.Service.AuthService;
import com.major2.Pick.PickApp.Service.DriverService;
import com.major2.Pick.PickApp.Service.UserService;
import com.major2.Pick.PickApp.Service.WalletService;
import com.major2.Pick.PickApp.Utils.GeometryUtils;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.locationtech.jts.geom.Point;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.security.auth.login.CredentialException;
import java.util.List;
import java.util.Set;

import static com.major2.Pick.PickApp.Entity.Enum.Role.DRIVER;

@Service
@Slf4j
public class AuthServiceImple  implements AuthService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ModelMapper mapper;

    @Autowired
    private  RiderServiceImple riderServiceImple;

    @Autowired
    private WalletService walletService;
    @Autowired
    private DriverRepo driverRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private  AuthenticationManager authenticationManager;

     @Autowired
     private UserService userService;

     @Autowired
     private SessionService sessionService;

     @Autowired
     private DriverServiceImple driverService;


    @Override
    public String[] login(LogInRequestDto logInRequestDto) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(logInRequestDto.getEmail(),logInRequestDto.getPassword()));
        User user = (User)authentication.getPrincipal();
        String token = jwtHelper.createToken(user);
        String refreshToken = jwtHelper.refreshToken(user);
        sessionService.generateSession(user,refreshToken);
        String tokens []= {token,refreshToken};
        return  tokens;
    }
    public String refreshToken(String refreshToken) throws CredentialException {
        // verifying with refreshToken with the secrete Key
        Long id = jwtHelper.getUserId(refreshToken);
        sessionService.validate(refreshToken);
        User user  = userService.getById(id);
        String newAccessToken =  jwtHelper.createToken(user);
        return  newAccessToken;

    }

    @Override
    public UserDto singUp(SignUpDto signUpDto) throws CredentialException {

        User user = userRepo.findByEmail(signUpDto.getEmail()).orElse(null);
        if(user!=null)
        {
            throw  new CredentialException("Cannot signUp user already exists from this email : " + signUpDto.getEmail());
        }

        user = mapper.map(signUpDto,User.class);
         user.setRoles(Set.of(Role.RIDER));
         user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setPassword(user.getPassword());
         user = userRepo.save(user);
         // User related Entity that means we are going create rider and wallet here only

        Rider rider  = riderServiceImple.createRider(user);
        walletService.createWallet(user);
        return mapper.map(user,UserDto.class);
    }


    @Override
    public DriverDto onBoardNewDriver(Long userId, OnBoardDto onBoardDto) {


        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id "+userId));

//        if(user.getRoles().contains(DRIVER))
//            throw new RuntimeConflictException("User with id "+userId+" is already a Driver");
        System.out.println(GeometryUtils.createPoint(onBoardDto.getCurrentLocation()));

        Driver createDriver = Driver.builder()
                .user(user)
                .rating(0.0)
                .currentLocation(GeometryUtils.createPoint(onBoardDto.getCurrentLocation()))
                .vehicleId(onBoardDto.getVehicleId())
                .available(true)
                .build();
        user.getRoles().add(Role.DRIVER);
        userRepo.save(user);
        Driver savedDriver = driverService.createDriver(createDriver);
        System.out.println(savedDriver.getUser());
        System.out.println(savedDriver.getId());
        System.out.println(savedDriver.getAvailable());
        System.out.println(savedDriver.getVehicleId());
        return mapper.map(savedDriver, DriverDto.class);
        //        User user = userRepo.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//        user.getRoles().add(Role.DRIVER);
//        userRepo.save(user);
//        Driver driver = new Driver();
//        driver.setAvailable(true);
//        driver.setCurrentLocation(null);
//        driver.setVehicleId(onBoardDto.getVehicleId());
//        driver.setRating(0.0);
//        driver.setUser(user);
//        return driverService.createDriver(driver);
    }

}
