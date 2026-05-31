package com.delivery.order.constant;

import lombok.Getter;

@Getter
public enum OrderConstant {
    CREATED("Created"),
    CONFIRMED("Confirmed"),
    PREPARING("Preparing"),
    PAYMENT_PENDING("Payment Pending"),
    PAYMENT_COMPLETED("Payment Completed"),
    PAYMENT_FAILED("Payment Failed"),
    OUT_FOR_DELIVERY("Out for Delivery"),
    DELIVERED("Delivered"),
    DRAFT("Draft"),
    CANCELLED("Cancelled");

    private final String status;

    OrderConstant(String status) {
        this.status = status;
    }

}
