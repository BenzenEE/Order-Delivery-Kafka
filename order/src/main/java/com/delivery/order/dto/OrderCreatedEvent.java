package com.delivery.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {
    private Long orderId;
    private String customerName;
    private String restaurantName;
    private String itemName;
    private Integer quantity;
    private BigDecimal price;
    private String status;
    private String deliveryAddress;
}
