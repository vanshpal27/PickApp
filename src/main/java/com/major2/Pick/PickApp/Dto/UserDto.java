package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.Enum.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;
    private String name;
    private String email;
//    private String password;
//    private Set<Role> roles;
}
