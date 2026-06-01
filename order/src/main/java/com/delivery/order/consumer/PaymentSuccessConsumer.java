package com.delivery.order.consumer;

import com.delivery.order.constant.OrderConstant;
import com.delivery.order.dto.OrderCreatedEvent;
import com.delivery.order.dto.PaymentEvent;
import com.delivery.order.model.Order;
import com.delivery.order.producer.OrderProducer;
import com.delivery.order.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentSuccessConsumer {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderProducer orderProducer;
    private static final Logger logger =
            LoggerFactory.getLogger(PaymentSuccessConsumer.class);

    @KafkaListener(topics = "payment-success", groupId = "order-service")
    public void consumePaymentSuccess(PaymentEvent paymentEvent){
        logger.info("Received payment success event! "+paymentEvent);
        Order order = orderRepository.findById(paymentEvent.getOrderId()).get();
        order.setStatus(OrderConstant.CONFIRMED.getStatus());
        Order storedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                storedOrder.getId(),
                storedOrder.getCustomerName(),
                storedOrder.getRestaurantName(),
                storedOrder.getItemName(),
                storedOrder.getQuantity(),
                storedOrder.getPrice(),
                storedOrder.getStatus(),
                storedOrder.getDeliveryAddress()
            );
        orderProducer.sendOrderCreatedEvent(event);
    }
}
