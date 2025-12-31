package com.category.controller;

import com.category.dto.SalonDto;
import com.category.modal.Category;
import com.category.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories/salon-owner")
public class SalonCategoryController {

    private final CategoryService categoryService;

    @PostMapping()
    public ResponseEntity<Category> createCategory(
            @RequestBody Category category
    ){
        SalonDto salonDto = new SalonDto();
        salonDto.setId(1L);
        Category saveCategory = categoryService.saveCategory(category, salonDto);
        return ResponseEntity.ok(saveCategory);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Long id
    ) throws Exception {
        SalonDto salonDto = new SalonDto();
        salonDto.setId(1L);
        categoryService.deleteCategoryById(id, salonDto.getId());

        return ResponseEntity.ok("Category deleted successfully");

    }

}
