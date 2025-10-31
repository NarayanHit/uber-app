// java
package com.parctice.project.uber.uber_app.configs;

import com.parctice.project.uber.uber_app.dto.PointDto;
import com.parctice.project.uber.uber_app.utils.GeometryUtil;
import org.geolatte.geom.Position;
import org.geolatte.geom.builder.DSL;
import org.locationtech.jts.geom.Point;
import org.modelmapper.ModelMapper;
import org.modelmapper.Converter;
import org.modelmapper.spi.MappingContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        // PointDto to Point conversion
        mapper.typeMap(PointDto.class, Point.class).setConverter(context ->{
            PointDto pointDto = context.getSource();
            return GeometryUtil.createPoint(pointDto);
        });

        // Point to PointDto conversion
        mapper.typeMap(Point.class, PointDto.class).setConverter(context -> {
            Point point = context.getSource();
            double[] coordinates = new double[]{point.getX(), point.getY()};
            return new PointDto(coordinates);
        });

        return mapper;
    }
}
