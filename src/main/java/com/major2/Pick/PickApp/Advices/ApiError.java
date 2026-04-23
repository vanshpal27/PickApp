package com.major2.Pick.PickApp.Advices;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Builder
@Setter
@Getter
public class ApiError {

    private  String message;
    private HttpStatus httpStatus;

}
