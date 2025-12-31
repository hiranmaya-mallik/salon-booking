package com.salon.controller;

import com.salon.dto.SalonDto;
import com.salon.dto.UserDto;
import com.salon.mapper.SalonMapper;
import com.salon.modal.Salon;
import com.salon.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/salons")
public class SalonController {

    private final SalonService salonService;

    private final SalonMapper salonMapper;

    @PostMapping
    public ResponseEntity<SalonDto> createSalon(@RequestBody SalonDto salonDto){

        UserDto userDto = new UserDto();
        userDto.setId(1L);
        Salon salon = salonService.createSalon(salonDto, userDto);
        SalonDto salonDto1 = salonMapper.entityToDto(salon);
        return ResponseEntity.ok(salonDto1);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SalonDto> updateSalon(
            @RequestBody SalonDto salonDto,
            @PathVariable("id") Long salonId
    ) throws Exception {

        UserDto userDto = new UserDto();
        userDto.setId(1L);
        Salon salon = salonService.updateSalon(salonDto, userDto, salonId);
        SalonDto salonDto1 = salonMapper.entityToDto(salon);
        return ResponseEntity.ok(salonDto1);
    }

    @GetMapping
    public ResponseEntity<List<SalonDto>> getSalons(){

        List<Salon> salons = salonService.getAllSalons();
        List<SalonDto> salonDtos = salons.stream().map((salon) ->
        {
            SalonDto salonDto = salonMapper.entityToDto(salon);
            return salonDto;
        }
        ).toList();

        return ResponseEntity.ok(salonDtos);
    }


    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDto> getSalonById(
            @PathVariable Long salonId
    ) throws Exception {
        Salon salon = salonService.getSalonById(salonId);
        SalonDto salonDto = salonMapper.entityToDto(salon);
        return ResponseEntity.ok(salonDto);
    }


    @GetMapping("/search")
    public ResponseEntity<List<SalonDto>> searchSalons(
            @RequestParam("city") String city
    ){
        List<Salon> salons = salonService.searchSalonByCity(city);

        List<SalonDto> salonDtos = salons.stream().map((salon) ->
        {
            SalonDto salonDto = salonMapper.entityToDto(salon);
            return salonDto;
        }
        ).toList();
        return ResponseEntity.ok(salonDtos);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<SalonDto> getSalonByOwnerId(
            @PathVariable Long ownerId){

        UserDto userDto = new UserDto();
        userDto.setId(1L);
        Salon salon = salonService.getSalonByOwnerId(userDto.getId());

        SalonDto salonDto = salonMapper.entityToDto(salon);
        return ResponseEntity.ok(salonDto);
    }
}