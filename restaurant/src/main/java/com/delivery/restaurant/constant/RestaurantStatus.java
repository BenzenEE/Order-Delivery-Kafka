package com.delivery.restaurant.constant;

import lombok.Getter;

@Getter
public enum RestaurantStatus {
    CONFIRMED("Confirmed"),
    REJECTED("Rejected"),
    PREPARING("Preparing"),
    READY("Ready");

    private final String status;

    RestaurantStatus(String status) {
        this.status = status;
    }
}
