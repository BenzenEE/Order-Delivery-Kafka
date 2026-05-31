package com.delivery.payment.service;

import com.delivery.payment.dto.PaymentRequestDTO;

public interface PaymentService {
    String storeTransaction(PaymentRequestDTO paymentRequestDTO);
}
