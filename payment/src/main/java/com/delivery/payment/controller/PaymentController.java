package com.delivery.payment.controller;

import com.delivery.payment.dto.PaymentRequestDTO;
import com.delivery.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<String> makePayment(@Valid @RequestBody PaymentRequestDTO paymentRequestDTO){
        String response = paymentService.storeTransaction(paymentRequestDTO);
        return ResponseEntity.status(200).body(response);
    }
}
