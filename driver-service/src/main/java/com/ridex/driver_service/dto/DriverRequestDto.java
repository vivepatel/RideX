package com.ridex.driver_service.dto;

import com.ridex.driver_service.entity.Avialability;
import com.ridex.driver_service.entity.Status;
import lombok.Data;


@Data
public class DriverRequestDto {
    private String name;
    private String email;
    private String phoneNumber;
    private String licenceNumber;
    private Status status;
    private Avialability availability;
}
