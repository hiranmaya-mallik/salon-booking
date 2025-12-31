package com.salon.service.impl;

import com.salon.dto.SalonDto;
import com.salon.dto.UserDto;
import com.salon.modal.Salon;
import com.salon.repository.SalonRepository;
import com.salon.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDto req, UserDto user) {

        Salon salon = new Salon();
        salon.setName(req.getName());
        salon.setAddress(req.getAddress());
        salon.setEmail(req.getEmail());
        salon.setCity(req.getCity());
        salon.setImages(req.getImages());
        salon.setOwnerId(user.getId());
        salon.setOpenTime(req.getOpenTime());
        salon.setCloseTime(req.getCloseTime());
        salon.setPhone(req.getPhone());
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDto salonDto, UserDto user, Long salonId) throws Exception {

        Salon existingSalon = salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not exist with id: " + salonId));


        if (existingSalon.getOwnerId() == null || !existingSalon.getOwnerId().equals(user.getId())) {
            throw new Exception("You dont have permission to update this salon");
        }

        existingSalon.setName(salonDto.getName());
        existingSalon.setEmail(salonDto.getEmail());
        existingSalon.setCity(salonDto.getCity());
        existingSalon.setAddress(salonDto.getAddress());
        existingSalon.setPhone(salonDto.getPhone());
        existingSalon.setOpenTime(salonDto.getOpenTime());
        existingSalon.setCloseTime(salonDto.getCloseTime());
        existingSalon.setImages(salonDto.getImages());

        return salonRepository.save(existingSalon);
    }


    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        Salon salon = salonRepository.findById(salonId).orElse(null);

        if (salon == null){
           throw new Exception("Salon not exist");
        }
        return salon;
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
