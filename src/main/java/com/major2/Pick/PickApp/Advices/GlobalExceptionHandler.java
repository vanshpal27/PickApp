package com.major2.Pick.PickApp.Advices;

import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Exception.RuntimeConflictException;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.AuthenticationException;
import javax.security.auth.login.CredentialException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeConflictException.class)
    public ResponseEntity<ApiResponse<?>> runtimeConflictException(RuntimeConflictException runtimeConflictException) {
        ApiError apiError = ApiError.builder().message(runtimeConflictException.getMessage()).httpStatus(HttpStatus.CONFLICT).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> resource(ResourceNotFoundException resourceNotFound)
    {
        ApiError apiError = ApiError.builder().message(resourceNotFound.getMessage()).httpStatus(HttpStatus.BAD_REQUEST).build();
        return  new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> method(MethodArgumentNotValidException methodArgumentNotValidException)
    {
        List<ObjectError> list = methodArgumentNotValidException.getAllErrors();
        Map<String,Object> response = new HashMap<>();
        list.stream().forEach(objectError -> {
            String field = ((FieldError) objectError).getField();
            String message = objectError.getDefaultMessage();
            response.put(field,message);
        });
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);

    }

    @ExceptionHandler(AuthenticationException.class)
    public  ResponseEntity<ApiResponse<?>> auth(AuthenticationException authenticationException)
    {
        ApiError apiError = ApiError.builder().message(authenticationException.getMessage()).httpStatus(HttpStatus.UNAUTHORIZED).build();
        return   new ResponseEntity<>(new ApiResponse<>(apiError),HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(JwtException.class)
    public  ResponseEntity<ApiResponse<?>> jwt(JwtException jwtException)
    {
        ApiError apiError = ApiError.builder().message(jwtException.getMessage()).httpStatus(HttpStatus.UNAUTHORIZED).build();
        return   new ResponseEntity<>(new ApiResponse<>(apiError),HttpStatus.UNAUTHORIZED);
    }
    @ExceptionHandler(CredentialException.class)
    public  ResponseEntity<ApiResponse<?>> jwt(CredentialException credentialException)
    {
        ApiError apiError = ApiError.builder().message(credentialException.getMessage()).httpStatus(HttpStatus.UNAUTHORIZED).build();
        return   new ResponseEntity<>(new ApiResponse<>(apiError),HttpStatus.UNAUTHORIZED);
    }


    }