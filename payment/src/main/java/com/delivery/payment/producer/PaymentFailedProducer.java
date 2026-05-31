package com.delivery.payment.producer;

import com.delivery.payment.dto.PaymentEvent;
import com.delivery.payment.model.Payment;
import com.delivery.payment.service.PaymentServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentFailedProducer {
    private static final Logger logger =
            LoggerFactory.getLogger(PaymentServiceImpl.class);
    @Autowired
    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    private final String TOPIC = "payment-failed";

    public void paymentFailed(Payment payment){
        PaymentEvent paymentEvent = new PaymentEvent(
                payment.getId(),
                payment.getPaymentReference(),
                payment.getPrice(),
                payment.getOrderId()
        );
        kafkaTemplate.send(TOPIC, paymentEvent);
        logger.info("Event published: "+ paymentEvent);
    }
}
