package com.ridex.driver_service.mapper;


import com.ridex.driver_service.dto.VehicleRequestDTO;
import com.ridex.driver_service.dto.VehicleResponseDTO;
import com.ridex.driver_service.entity.Vehicle;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VehicleMapper {

    VehicleResponseDTO toDTO(Vehicle vehicle);
    Vehicle toEntity(VehicleRequestDTO vehicleRequestDTO);


}
