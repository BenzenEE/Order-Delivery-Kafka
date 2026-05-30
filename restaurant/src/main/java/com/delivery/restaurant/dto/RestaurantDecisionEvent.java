package com.delivery.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantDecisionEvent {
    private Long orderId;
    private String restaurantName;
    private String status;
    private LocalDateTime decisionTime;
}
