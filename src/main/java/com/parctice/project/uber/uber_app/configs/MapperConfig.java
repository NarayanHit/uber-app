package com.parctice.project.uber.uber_app.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
