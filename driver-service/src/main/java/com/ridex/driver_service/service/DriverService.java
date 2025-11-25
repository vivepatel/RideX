package com.ridex.driver_service.service;


import com.ridex.driver_service.dto.DriverRequestDto;
import com.ridex.driver_service.dto.DriverResponseDTO;
import com.ridex.driver_service.entity.Driver;
import com.ridex.driver_service.mapper.DriverMapper;
import com.ridex.driver_service.repository.Driverrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DriverService {


      private  final Driverrepository driverrepository;

      private final DriverMapper driverMapper;



    public DriverService(Driverrepository driverrepository,DriverMapper driverMapper) {
        this.driverrepository = driverrepository;
        this.driverMapper=driverMapper;
    }

     public DriverResponseDTO createDriver(DriverRequestDto driverRequestDto)
     {

         if(driverRequestDto==null)
         {
             throw new RuntimeException("The Details of the driver is empty please fill the details");
         }
         Driver driver = driverMapper.toEntity(driverRequestDto);
         driverrepository.save(driver);
         DriverResponseDTO driverResponseDTO = driverMapper.toDto(driver);
         return  driverResponseDTO;

     }
}
