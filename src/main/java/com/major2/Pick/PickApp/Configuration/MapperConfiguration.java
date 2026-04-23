package com.major2.Pick.PickApp.Configuration;

import com.major2.Pick.PickApp.Dto.PointDto;
import com.major2.Pick.PickApp.Dto.UserDto;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Utils.GeometryUtils;
import org.locationtech.jts.geom.Point;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfiguration {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        // Point mapping (your existing)
        mapper.typeMap(PointDto.class, Point.class).setConverter(context -> {
            PointDto pointDto = context.getSource();
            return GeometryUtils.createPoint(pointDto);
        });

        mapper.typeMap(Point.class, PointDto.class).setConverter(context -> {
            Point point = context.getSource();
            double coordinates[] = {
                    point.getX(),
                    point.getY()
            };
            return new PointDto(coordinates);
        });


        mapper.typeMap(User.class, UserDto.class).setConverter(context -> {
            User user = context.getSource();

            UserDto dto = new UserDto();
            dto.setId(user.getId());
            dto.setName(user.getName()); // adjust fields
            dto.setEmail(user.getEmail());


            return dto;
        });

        return mapper;
    }

}
