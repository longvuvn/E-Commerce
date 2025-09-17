package com.microservices.product_service.service;

import com.microservices.product_service.dto.category.CategoryResponse;
import com.microservices.product_service.dto.category.CreateCategory;
import com.microservices.product_service.dto.category.DeleteCategory;
import com.microservices.product_service.dto.category.UpdateCategory;
import com.microservices.product_service.model.Category;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();
    CategoryResponse createCategory(CreateCategory category);
    CategoryResponse updateCategory(UpdateCategory category, String id);
    void deleteCategory(DeleteCategory deleteCategory);
}
