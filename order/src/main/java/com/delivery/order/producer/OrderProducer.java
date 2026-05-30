package com.delivery.order.producer;

import com.delivery.order.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class OrderProducer {
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private static final String TOPIC = "order-created";
    private static final Logger logger =
            LoggerFactory.getLogger(OrderProducer.class);

    public void sendOrderCreatedEvent(OrderCreatedEvent orderCreatedEvent){
        kafkaTemplate.send(TOPIC, orderCreatedEvent);
        logger.info("Event published: "+ orderCreatedEvent);
    }
}
