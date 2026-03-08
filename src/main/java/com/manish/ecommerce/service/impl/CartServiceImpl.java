package com.manish.ecommerce.service.impl;

import com.manish.ecommerce.dto.AddToCartRequest;
import com.manish.ecommerce.dto.CartItemResponse;
import com.manish.ecommerce.dto.CartResponse;
import com.manish.ecommerce.entity.Cart;
import com.manish.ecommerce.entity.CartItem;
import com.manish.ecommerce.entity.Product;
import com.manish.ecommerce.entity.User;
import com.manish.ecommerce.exception.ResourceNotFoundException;
import com.manish.ecommerce.repository.CartRepository;
import com.manish.ecommerce.repository.ProductRepository;
import com.manish.ecommerce.repository.UserRepository;
import com.manish.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private CartResponse mapToCartResponse(Cart cart) {

        List<CartItemResponse> items = cart.getItems().stream()
                .map(item -> {
                    double subTotal = item.getProduct().getPrice() * item.getQuantity();

                    return CartItemResponse.builder()
                            .productId(item.getProduct().getId())
                            .productName(item.getProduct().getName())
                            .price(item.getProduct().getPrice())
                            .quantity(item.getQuantity())
                            .subTotal(subTotal)
                            .build();
                })
                .toList();

        double total = items.stream()
                .mapToDouble(CartItemResponse::getSubTotal)
                .sum();

        return CartResponse.builder()
                .cartId(cart.getId())
                .items(items)
                .totalAmount(total)
                .build();
    }

    @Override
    public CartResponse addToCart(AddToCartRequest request) {

        User user = getCurrentUser();

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder().user(user).build();
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getStock() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock available");
        }

        Optional<CartItem> existingItem = cart.getItems()
                .stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            int newQuantity = item.getQuantity() + request.getQuantity();

            if (newQuantity > product.getStock()) {
                throw new RuntimeException("Quantity exceeds available stock");
            }

            item.setQuantity(newQuantity);
        } else {
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(request.getQuantity())
                    .build();

            cart.getItems().add(newItem);
        }

        cartRepository.save(cart);

        return mapToCartResponse(cart);
    }

    @Override
    public CartResponse viewCart() {

        User user = getCurrentUser();

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .user(user)
                            .build();
                    return cartRepository.save(newCart);
                });

        return mapToCartResponse(cart);
    }

    @Override
    public CartResponse updateQuantity(Long productId, Integer quantity) {

        if (quantity < 1) {
            throw new RuntimeException("Quantity must be at least 1");
        }

        User user = getCurrentUser();

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Product not found in cart"));

        Product product = item.getProduct();

        if (quantity > product.getStock()) {
            throw new RuntimeException("Requested quantity exceeds available stock");
        }

        item.setQuantity(quantity);

        cartRepository.save(cart);

        return mapToCartResponse(cart);
    }

    @Override
    public void removeItem(Long productId) {

        User user = getCurrentUser();

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Product not found in cart"));

        cart.getItems().remove(item);

        cartRepository.save(cart);
    }
}