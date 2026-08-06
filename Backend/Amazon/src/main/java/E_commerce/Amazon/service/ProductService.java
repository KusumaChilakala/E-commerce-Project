package E_commerce.Amazon.service;

//package com.ecommerce.service;

import E_commerce.Amazon.dto.ProductRequest;
import E_commerce.Amazon.dto.ProductResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);
    ProductResponse getProductById(Long id);
    List<ProductResponse> getAllProducts();
    ProductResponse updateProduct(ProductRequest req ,Long id);

    void deleteById(Long id);
}
