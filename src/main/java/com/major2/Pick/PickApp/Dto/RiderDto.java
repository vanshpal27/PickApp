package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RiderDto {
    private Long id;
    private UserDto user;
    private Double rating;
}
