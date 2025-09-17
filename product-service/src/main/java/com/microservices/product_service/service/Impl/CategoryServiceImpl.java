package com.microservices.product_service.service.Impl;


import com.microservices.product_service.dto.category.CategoryResponse;
import com.microservices.product_service.dto.category.CreateCategory;
import com.microservices.product_service.dto.category.DeleteCategory;
import com.microservices.product_service.dto.category.UpdateCategory;
import com.microservices.product_service.enums.CategoryStatus;
import com.microservices.product_service.handler.exception.CategoryNotFoundException;
import com.microservices.product_service.model.Category;
import com.microservices.product_service.repositories.CategoryRepository;
import com.microservices.product_service.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(category -> modelMapper.map(category, CategoryResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse createCategory(CreateCategory category) {
        Category newCategory = modelMapper.map(category, Category.class);
        newCategory.setStatus(CategoryStatus.ACTIVE);
        Category savedCategory = categoryRepository.save(newCategory);
        return modelMapper.map(savedCategory, CategoryResponse.class);
    }

    @Override
    public CategoryResponse updateCategory(UpdateCategory category, String id) {
        UUID categoryId = UUID.fromString(id);
        Category updatecategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        updatecategory.setName(category.getName());
        updatecategory.setStatus(CategoryStatus.valueOf(category.getStatus()));
        Category updated = categoryRepository.save(updatecategory);
        return modelMapper.map(updated, CategoryResponse.class);
    }

    @Override
    public void deleteCategory(DeleteCategory deleteCategory) {
        Category delete = categoryRepository.findById(UUID.fromString(deleteCategory.getId()))
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        if(delete.getStatus() == CategoryStatus.ACTIVE){
            throw new RuntimeException("Category is already active");
        }
        categoryRepository.delete(delete);
    }
}
