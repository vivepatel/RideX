package com.ridex.driver_service.dto;

import com.ridex.driver_service.entity.Vehicletype;
import lombok.Data;


@Data
public class VehicleRequestDTO {

    private Vehicletype vehicletype;
    private String brandName;
    private String model;
    private String color;
    private String plateNumber;
    private boolean isDefaultVehicle;
    private Long driverId;
}
