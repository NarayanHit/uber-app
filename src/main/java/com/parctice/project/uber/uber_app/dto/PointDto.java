package com.parctice.project.uber.uber_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PointDto {

    private double[] coordinates;
    private final String type ="Point";
}
