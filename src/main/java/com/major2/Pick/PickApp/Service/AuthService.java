package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Dto.*;

import javax.security.auth.login.CredentialException;

public interface AuthService {
    String[] login(LogInRequestDto logInRequestDto);
    UserDto singUp(SignUpDto signUpDto) throws CredentialException;
    DriverDto onBoardNewDriver(Long userId, OnBoardDto onBoardDto);
}
