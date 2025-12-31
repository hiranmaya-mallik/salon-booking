package com.salon.service;

import com.salon.dto.SalonDto;
import com.salon.dto.UserDto;
import com.salon.modal.Salon;

import java.util.List;

public interface SalonService {

    Salon createSalon(SalonDto req, UserDto user);

    Salon updateSalon(SalonDto salon, UserDto user, Long salonId) throws Exception;

    List<Salon> getAllSalons();

    Salon getSalonById(Long salonId) throws Exception;

    Salon getSalonByOwnerId(Long ownerId);

    List<Salon> searchSalonByCity(String city);


}
