package com.service.service;

import com.service.dto.CategoryDto;
import com.service.dto.SalonDto;
import com.service.dto.ServiceDto;
import com.service.modal.ServiceOffering;

import java.util.List;
import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDto salonDto,
                                  ServiceDto serviceDto,
                                  CategoryDto categoryDto);


    ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId);

    Set<ServiceOffering> getServicesByIds(Set<Long> ids);

    ServiceOffering getServiceById(Long id) throws Exception;
}
