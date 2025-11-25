package com.ridex.driver_service.repository;

import com.ridex.driver_service.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface Driverrepository extends JpaRepository<Driver,Long> {

}
