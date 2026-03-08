package com.manish.ecommerce.controller;

import com.manish.ecommerce.common.ApiResponse;
import com.manish.ecommerce.dto.AddToCartRequest;
import com.manish.ecommerce.dto.CartResponse;
import com.manish.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ApiResponse<CartResponse> addToCart(@Valid @RequestBody AddToCartRequest request) {

        return ApiResponse.<CartResponse>builder()
                .success(true)
                .message("Item added to cart")
                .data(cartService.addToCart(request))
                .build();
    }

    @GetMapping
    public ApiResponse<CartResponse> viewCart() {

        return ApiResponse.<CartResponse>builder()
                .success(true)
                .message("Cart fetched successfully")
                .data(cartService.viewCart())
                .build();
    }

    @PutMapping("/{productId}")
    public ApiResponse<CartResponse> updateQuantity(
            @PathVariable Long productId,
            @RequestParam Integer quantity
    ) {

        return ApiResponse.<CartResponse>builder()
                .success(true)
                .message("Cart updated successfully")
                .data(cartService.updateQuantity(productId, quantity))
                .build();
    }

    @DeleteMapping("/{productId}")
    public ApiResponse<String> removeItem(@PathVariable Long productId) {

        cartService.removeItem(productId);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Item removed from cart")
                .build();
    }
}