package com.parctice.project.uber.uber_app.dto;

import lombok.Data;

import java.util.List;

@Data
public class OSRMResponseDTO {

    private List<OSRMRoute> routes;
}
