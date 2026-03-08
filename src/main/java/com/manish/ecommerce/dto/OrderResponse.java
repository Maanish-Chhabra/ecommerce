package com.manish.ecommerce.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

    private Long orderId;
    private Double totalAmount;
    private LocalDateTime createdAt;
    private List<CartItemResponse> items;
}