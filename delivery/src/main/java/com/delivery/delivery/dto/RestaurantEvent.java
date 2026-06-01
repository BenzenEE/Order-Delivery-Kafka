package com.delivery.delivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantEvent {
    private Long orderId;
    private String restaurantName;
    private String status;
    private String customerName;
    private String deliveryAddress;
    private LocalDateTime decisionTime;
}
