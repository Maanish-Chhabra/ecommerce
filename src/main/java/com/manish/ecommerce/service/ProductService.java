package com.manish.ecommerce.service;

import com.manish.ecommerce.dto.ProductRequest;
import com.manish.ecommerce.dto.ProductResponse;
import com.manish.ecommerce.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {

    ProductResponse addProduct(ProductRequest request);
    Page<ProductResponse> getAllProducts(int page, int size);
    ProductResponse updateProduct(Long id, ProductRequest request);
    void deleteProduct(Long id);
}