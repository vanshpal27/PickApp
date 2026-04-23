package com.major2.Pick.PickApp.Security;

import com.major2.Pick.PickApp.Dto.LogInRequestDto;
import com.major2.Pick.PickApp.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthMan {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtHelper jwtHelper;

    public String getToken(LogInRequestDto logInRequestDto)
    {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(logInRequestDto.getEmail(), logInRequestDto.getPassword()));
        User user = (User) authentication.getPrincipal();
        return   jwtHelper.createToken(user);
    }
}
