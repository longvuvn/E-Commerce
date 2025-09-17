package com.microservices.product_service.service;

import com.microservices.product_service.dto.product.*;
import com.microservices.product_service.model.Product;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(String id);
    ProductResponse createProduct(CreateProduct product);
    ProductResponse updateProduct(UpdateProduct product, String id);
    void deleteProduct(DeleteProduct deleteProduct);
    List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> products);
}
