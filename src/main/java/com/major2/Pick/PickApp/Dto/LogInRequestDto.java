package com.major2.Pick.PickApp.Dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class LogInRequestDto {

    private String email;
    private  String password;
}
