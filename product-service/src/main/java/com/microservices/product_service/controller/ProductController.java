package com.microservices.product_service.controller;


import com.microservices.product_service.dto.product.*;
import com.microservices.product_service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    @Value("${app.message}")
    private String message;

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {
        List<ProductResponse> products = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable String id) {
        ProductResponse product = productService.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProduct product) {
        ProductResponse created = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/purchase")
    public ResponseEntity<List<ProductPurchaseResponse>> purchase(@RequestBody List<ProductPurchaseRequest> products) {
        List<ProductPurchaseResponse> purchasedProducts = productService.purchaseProducts(products);
        return ResponseEntity.status(HttpStatus.OK).body(purchasedProducts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@RequestBody UpdateProduct product, @PathVariable String id) {
        ProductResponse updated = productService.updateProduct(product, id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable DeleteProduct id) {
        productService.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/test")
    public String getMessage() {
        return message;
    }
}
