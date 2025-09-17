package com.microservices.product_service.controller;


import com.microservices.product_service.dto.category.CategoryResponse;
import com.microservices.product_service.dto.category.CreateCategory;
import com.microservices.product_service.dto.category.DeleteCategory;
import com.microservices.product_service.dto.category.UpdateCategory;
import com.microservices.product_service.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;


    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAll(){
        List<CategoryResponse> categories = categoryService.getAllCategories();
        return ResponseEntity.status(HttpStatus.OK).body(categories);
    }


    @PostMapping
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CreateCategory category){
        CategoryResponse created = categoryService.createCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> update(@RequestBody UpdateCategory category, @PathVariable String id){
        CategoryResponse updated = categoryService.updateCategory(category, id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable DeleteCategory id){
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
