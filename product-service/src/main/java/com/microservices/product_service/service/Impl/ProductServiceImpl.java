package com.microservices.product_service.service.Impl;


import com.microservices.product_service.dto.product.*;
import com.microservices.product_service.enums.ProductStatus;
import com.microservices.product_service.handler.exception.ProductNotFoundException;
import com.microservices.product_service.handler.exception.ProductPurchaseException;
import com.microservices.product_service.model.Category;
import com.microservices.product_service.model.Product;
import com.microservices.product_service.repositories.CategoryRepository;
import com.microservices.product_service.repositories.ProductRepository;
import com.microservices.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getProductById(String id) {
        UUID productId = UUID.fromString(id);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
        return modelMapper.map(product, ProductResponse.class);
    }

    @Override
    public ProductResponse createProduct(CreateProduct product) {
        UUID categoryId = UUID.fromString(product.getCategoryId());
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ProductNotFoundException("Category not found with id: " + product.getCategoryId()));

        Product newProduct = modelMapper.map(product, Product.class);
        newProduct.setId(null);
        newProduct.setStatus(ProductStatus.ACTIVE);
        newProduct.setCategory(category);

        Product savedProduct = productRepository.save(newProduct);
        return modelMapper.map(savedProduct, ProductResponse.class);
    }

    @Override
    public ProductResponse updateProduct(UpdateProduct product, String id) {
        UUID productId = UUID.fromString(id);
        Product existing = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        UUID categoryId = UUID.fromString(product.getCategoryId());
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setQuantity(product.getQuantity());
        existing.setCategory(category);
        existing.setStatus(ProductStatus.valueOf(product.getStatus()));
        existing.setUpdatedAt(Instant.now());
        Product updated = productRepository.save(existing);
        return modelMapper.map(updated, ProductResponse.class);
    }

    @Override
    public void deleteProduct(DeleteProduct deleteProduct) {
        Product product = productRepository.findById(UUID.fromString(deleteProduct.getId()))
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if(product.getStatus() == ProductStatus.ACTIVE){
            throw new ProductNotFoundException  ("Product is already active");
        }
        productRepository.delete(product);
    }

    @Transactional(rollbackFor = ProductPurchaseException.class)
    @Override
    public List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> products) {
        var productIds = products
                .stream()
                .map(p -> UUID.fromString(p.getProductId()))
                .toList();

        var storedProducts = productRepository.findAllByIdInOrderById(productIds);

        if (productIds.size() != storedProducts.size()) {
            throw new ProductPurchaseException("One or more products does not exist");
        }

        var sortedRequest = products
                .stream()
                .sorted(Comparator.comparing(ProductPurchaseRequest::getProductId))
                .toList();
        var purchasedProducts = new ArrayList<ProductPurchaseResponse>();
        for (int i = 0; i < storedProducts.size(); i++) {
            var product = storedProducts.get(i);
            var productRequest = sortedRequest.get(i);
            if (product.getQuantity() < productRequest.getQuantity()) {
                throw new ProductPurchaseException("Insufficient stock quantity for product with ID:: " + productRequest.getProductId());
            }
            var newAvailableQuantity = product.getQuantity() - productRequest.getQuantity();
            product.setQuantity(newAvailableQuantity);
            productRepository.save(product);
            purchasedProducts.add(modelMapper.map(product, ProductPurchaseResponse.class));
        }
        return purchasedProducts;
    }
}
