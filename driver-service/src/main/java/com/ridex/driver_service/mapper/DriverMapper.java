package com.ridex.driver_service.mapper;

import com.ridex.driver_service.dto.DriverRequestDto;
import com.ridex.driver_service.dto.DriverResponseDTO;
import com.ridex.driver_service.entity.Driver;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface DriverMapper {


        DriverResponseDTO toDto(Driver driver);
        Driver toEntity(DriverRequestDto dto);
    }

