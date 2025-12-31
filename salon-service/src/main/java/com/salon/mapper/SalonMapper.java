package com.salon.mapper;

import com.salon.dto.SalonDto;
import com.salon.modal.Salon;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class SalonMapper {

    private final ModelMapper modelMapper;

    public SalonMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public SalonDto entityToDto(Salon salon) {
        return modelMapper.map(salon, SalonDto.class);
    }

    public Salon dtoToEntity(SalonDto salonDto) {
        return modelMapper.map(salonDto, Salon.class);
    }
}
