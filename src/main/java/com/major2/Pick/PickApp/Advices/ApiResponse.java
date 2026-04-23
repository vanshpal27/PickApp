package com.major2.Pick.PickApp.Advices;

import lombok.*;
import org.hibernate.annotations.SecondaryRow;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@Setter
@Getter
public class ApiResponse<T> {

    private LocalDateTime localDateTime;
    private T body;
    private ApiError apiError;

    public ApiResponse()
    {
        this.localDateTime = LocalDateTime.now();
    }

    public ApiResponse(T body)
    {
        this();
        this.body = body;
    }

    public  ApiResponse(ApiError apiError)
    {
        this();
        this.apiError  = apiError;
    }
}
