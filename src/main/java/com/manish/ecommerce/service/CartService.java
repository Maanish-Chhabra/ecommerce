package com.manish.ecommerce.service;

import com.manish.ecommerce.dto.*;

public interface CartService {

    CartResponse addToCart(AddToCartRequest request);

    CartResponse viewCart();

    CartResponse updateQuantity(Long productId, Integer quantity);

    void removeItem(Long productId);
}