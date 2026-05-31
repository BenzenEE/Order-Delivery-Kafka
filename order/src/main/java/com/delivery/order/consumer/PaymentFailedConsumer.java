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

public class PaymentFailedConsumer {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderProducer orderProducer;
    private static final Logger logger =
            LoggerFactory.getLogger(PaymentSuccessConsumer.class);

    @KafkaListener(topics = "payment-failed", groupId = "order-service")
    public void consumePaymentFailed(PaymentEvent paymentEvent){
        logger.info("Received payment failed event! "+paymentEvent);
        Order order = orderRepository.findById(paymentEvent.getOrderId()).get();
        order.setStatus(OrderConstant.PAYMENT_FAILED.getStatus());
        Order storedOrder = orderRepository.save(order);
    }
}
