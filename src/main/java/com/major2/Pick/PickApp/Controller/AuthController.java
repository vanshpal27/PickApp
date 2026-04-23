package com.major2.Pick.PickApp.Controller;

import com.major2.Pick.PickApp.Advices.ApiResponse;
import com.major2.Pick.PickApp.Dto.*;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Service.AuthService;
import com.major2.Pick.PickApp.Service.Implementation.AuthServiceImple;
import com.major2.Pick.PickApp.Service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.CredentialException;
import java.util.Arrays;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {


    private final AuthServiceImple authServiceImple;


    @PostMapping("/signUp")
    public ResponseEntity<UserDto> signUp(@RequestBody SignUpDto signUpDto) throws CredentialException {
        UserDto userDto = authServiceImple.singUp(signUpDto);
        log.info(userDto.toString());
        return new ResponseEntity<>(userDto, HttpStatus.CREATED);
    }

    @PostMapping("/logIn")
    public ResponseEntity<LogInResponseDto> logIn(@RequestBody LogInRequestDto logInRequestDto, HttpServletResponse httpServletResponse)
    {
         String tokens[] = authServiceImple.login(logInRequestDto);

         Cookie cookie = new Cookie("refreshToken",tokens[1]);

        cookie.setHttpOnly(true);

         httpServletResponse.addCookie(cookie);

         LogInResponseDto logInResponseDto = LogInResponseDto.builder().token(tokens[0]).build();
         return  new ResponseEntity<>(logInResponseDto,HttpStatus.CREATED);
    }

//    @Secured("ROLE_ADMIN")
    @PostMapping("/addNewDriver/{userId}")
    public  DriverDto addNewDriver(@PathVariable Long userId, @RequestBody OnBoardDto onBoardDto)
    {
       return authServiceImple.onBoardNewDriver(userId,onBoardDto);
    }

//    @PostMapping("/refresh")
//    public  ResponseEntity<LogInResponseDto> refreshToken(HttpServletRequest httpServletRequest) throws CredentialException {
//      String refreshToken = Arrays.stream(httpServletRequest.getCookies())
//              .filter(cookie ->  cookie.getName().equals("refreshToken"))
//              .findFirst()
//              .map(cookie -> cookie.getValue())
//              .orElseThrow(()->  new ResourceNotFoundException("refreshToken not found!!"));
//
//        String newAccessToken  = authServiceImple.refreshToken(refreshToken);
//
//        LogInResponseDto logInResponseDto = LogInResponseDto.builder().token(newAccessToken).build();
//        return  new ResponseEntity<>(logInResponseDto,HttpStatus.CREATED);
//
//    }
@PostMapping("/refresh")
private ResponseEntity<LogInResponseDto> refreshToken(HttpServletRequest httpServletRequest) throws CredentialException {
    String refreshToken = Arrays.stream(httpServletRequest.getCookies())
            .filter(cookie -> "refreshToken".equals(cookie.getName()))
            .findFirst()
            .map(cookie -> cookie.getValue())
            .orElseThrow(()-> new AuthenticationServiceException("RefreshToken is not valid"));

    String newAccessToken  = authServiceImple.refreshToken(refreshToken);

        LogInResponseDto logInResponseDto = LogInResponseDto.builder().token(newAccessToken).build();
        return  new ResponseEntity<>(logInResponseDto,HttpStatus.CREATED);


}
}
