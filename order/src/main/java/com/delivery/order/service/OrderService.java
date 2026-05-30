package com.delivery.order.service;


import com.delivery.order.dto.OrderRequestDTO;
import com.delivery.order.dto.OrderResponseDTO;
import com.delivery.order.model.Order;

public interface OrderService {
    OrderResponseDTO storeOrder(OrderRequestDTO order);
}
