package com.ridex.driver_service.dto;

import com.ridex.driver_service.entity.Avialability;
import com.ridex.driver_service.entity.Status;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class DriverResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String licenceNumber;
    private Status status;
    private Avialability availability;
    private double rating;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
