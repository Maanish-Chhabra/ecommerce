package com.manish.ecommerce.service;

import com.manish.ecommerce.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder();

    List<OrderResponse> getUserOrders();

    OrderResponse getOrderById(Long orderId);
}