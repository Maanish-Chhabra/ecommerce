package com.manish.ecommerce.controller;

import com.manish.ecommerce.common.ApiResponse;
import com.manish.ecommerce.dto.ProductRequest;
import com.manish.ecommerce.dto.ProductResponse;
import com.manish.ecommerce.entity.Product;
import com.manish.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/admin/products")
    public ApiResponse<ProductResponse> addProduct(@Valid @RequestBody ProductRequest request) {

        return ApiResponse.<ProductResponse>builder()
                .success(true)
                .message("Product created successfully")
                .data(productService.addProduct(request))
                .build();
    }

    @GetMapping("/user/products")
    public ApiResponse<Page<ProductResponse>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {

        return ApiResponse.<Page<ProductResponse>>builder()
                .success(true)
                .message("Products fetched successfully")
                .data(productService.getAllProducts(page, size))
                .build();
    }

    @PutMapping("/admin/products/{id}")
    public ApiResponse<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request
    ) {

        return ApiResponse.<ProductResponse>builder()
                .success(true)
                .message("Product updated successfully")
                .data(productService.updateProduct(id, request))
                .build();
    }

    @DeleteMapping("/admin/products/{id}")
    public ApiResponse<String> deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Product deleted successfully")
                .data(null)
                .build();
    }
}