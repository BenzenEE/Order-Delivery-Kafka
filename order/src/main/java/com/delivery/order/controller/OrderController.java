package com.delivery.order.controller;

import com.delivery.order.dto.OrderRequestDTO;
import com.delivery.order.dto.OrderResponseDTO;
import com.delivery.order.model.Order;
import com.delivery.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;
    @PostMapping("/store-order")
    public ResponseEntity<OrderResponseDTO> storeOrder(@Valid @RequestBody OrderRequestDTO order){
        OrderResponseDTO storedOrder = orderService.storeOrder(order);
        return ResponseEntity.status(200).body(storedOrder);
    }
}
