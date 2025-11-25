package com.ridex.driver_service.controller;


import com.ridex.driver_service.dto.DriverRequestDto;
import com.ridex.driver_service.dto.DriverResponseDTO;
import com.ridex.driver_service.entity.Driver;
import com.ridex.driver_service.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/driver")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/addDriver")
    public ResponseEntity<DriverResponseDTO> addDriver(@RequestBody DriverRequestDto driverRequestDto)
    {
        return ResponseEntity.ok(driverService.createDriver(driverRequestDto));
    }
}
