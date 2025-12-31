package com.service.controller;

import com.service.dto.CategoryDto;
import com.service.dto.SalonDto;
import com.service.dto.ServiceDto;
import com.service.modal.ServiceOffering;
import com.service.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    @PostMapping
    public ResponseEntity<ServiceOffering> createService(
            @RequestBody ServiceDto serviceDto
    ){

        SalonDto salonDto = new SalonDto();
        salonDto.setId(1L);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(serviceDto.getCategory());

        ServiceOffering serviceOffering = serviceOfferingService
                .createService(salonDto, serviceDto, categoryDto);

        return ResponseEntity.ok(serviceOffering);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ServiceOffering> updateService(
            @PathVariable Long serviceId,
            @RequestBody ServiceOffering serviceOffering
    ) throws Exception {
        ServiceOffering serviceOfferings = serviceOfferingService
                .updateService(serviceId, serviceOffering);

        return ResponseEntity.ok(serviceOfferings);
    }
}
