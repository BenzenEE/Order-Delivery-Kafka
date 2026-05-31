package com.delivery.payment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {
    @NotBlank
    private BigDecimal price;
    @NotBlank
    private String paymentType;
    @NotBlank
    private Long orderId;
    @NotBlank
    private Long restaurantId;
}
