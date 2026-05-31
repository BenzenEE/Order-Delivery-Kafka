package com.delivery.order.service;

import com.delivery.order.constant.OrderConstant;
import com.delivery.order.dto.OrderCreatedEvent;
import com.delivery.order.dto.OrderRequestDTO;
import com.delivery.order.dto.OrderResponseDTO;
import com.delivery.order.exception.OrderPlacementException;
import com.delivery.order.model.Order;
import com.delivery.order.producer.OrderProducer;
import com.delivery.order.repository.OrderRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{
    private OrderRepository orderRepository;
    private ModelMapper modelMapper;
    private OrderProducer orderProducer;
    private static final Logger logger =
            LoggerFactory.getLogger(OrderServiceImpl.class);
    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository, ModelMapper modelMapper, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.modelMapper = modelMapper;
        this.orderProducer = orderProducer;
    }

    @Override
    public OrderResponseDTO storeOrder(OrderRequestDTO order) {
        try {
            // Checking the order is in Draft stage or not
            String orderStatus = order.getStatus()
                    .equalsIgnoreCase(OrderConstant.CREATED.getStatus())
                    ? OrderConstant.CREATED.getStatus()
                    : OrderConstant.DRAFT.getStatus();

            Order orderEntity = modelMapper.map(order, Order.class);
            orderEntity.setStatus(orderStatus);
            orderEntity.setCreatedAt(java.time.LocalDateTime.now());

            // Saving the order
            Order savedOrder = orderRepository.save(orderEntity);

            return modelMapper.map(savedOrder, OrderResponseDTO.class);
        }catch(Exception exception){
            logger.error("Error, "+ exception.getMessage());
            throw new OrderPlacementException("Failed to store the order! "+exception.getMessage());
        }
    }
}
