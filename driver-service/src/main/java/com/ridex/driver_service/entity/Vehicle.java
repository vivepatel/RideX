package com.ridex.driver_service.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Enumerated(EnumType.STRING)
    private Vehicletype vehicletype;

    private String brandName;

    private String model;

    private String color;

    private String plateNumber;

    private boolean isDefaultVehicle;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;


}
