package com.delivery.delivery.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String deliveryPartner;
    @Column(nullable = false)
    private Long orderId;
    @Column(nullable = false)
    private String restaurantName;
    @Column(nullable = false)
    private String customerName;
    @Column(nullable = false)
    private String deliveryAddress;
}
