package com.ecommerce.order.dto;

import lombok.Data;

@Data
public class CartItemResponse{
    private Long productId;
    private Integer quantity;
}

