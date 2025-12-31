package com.category.service;

import com.category.dto.SalonDto;
import com.category.modal.Category;

import java.util.Set;

public interface CategoryService {
    Category saveCategory(Category category, SalonDto salonDto);
    Set<Category> getAllCategoriesBySalon(Long id);
    Category getCategoryById(Long id) throws Exception;
    void deleteCategoryById(Long id, Long salonId) throws Exception;
}
