package com.parctice.project.uber.uber_app.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PointDto {

    private double[] coordinates;
    private final String type ="Point";

    public PointDto(double[] coordinates) {
        this.coordinates = coordinates;
    }
}
