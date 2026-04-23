package com.major2.Pick.PickApp.Configuration;

import com.major2.Pick.PickApp.Dto.PointDto;
import com.major2.Pick.PickApp.Dto.UserDto;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Utils.GeometryUtils;
import jakarta.annotation.PostConstruct;

import org.locationtech.jts.geom.Point;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;

import java.awt.*;

@Configuration
public class ProjectConfiguration {



    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return  authenticationConfiguration.getAuthenticationManager();
    }
}
