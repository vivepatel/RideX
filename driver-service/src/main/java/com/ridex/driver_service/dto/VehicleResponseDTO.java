package com.ridex.driver_service.dto;

import com.ridex.driver_service.entity.Vehicletype;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class VehicleResponseDTO {

    private long id;
    private Vehicletype vehicletype;
    private String brandName;
    private String model;
    private String color;
    private String plateNumber;
    private boolean isDefaultVehicle;
    private LocalDateTime createdAt;

    // return only driverId instead of whole Driver object
    private Long driverId;
}
