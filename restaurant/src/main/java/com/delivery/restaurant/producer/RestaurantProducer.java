package com.delivery.restaurant.producer;

import com.delivery.restaurant.dto.RestaurantDecisionEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RestaurantProducer {
    @Autowired
    private KafkaTemplate<String, RestaurantDecisionEvent> kafkaTemplate;
    private final String RESTAURANT_CONFIRMED_TOPIC = "restaurant-confirmed";
    private final String RESTAURANT_REJECTED_TOPIC = "restaurant-rejected";
    public void decisionConfirmed(RestaurantDecisionEvent restaurantDecisionEvent){
        kafkaTemplate.send(RESTAURANT_CONFIRMED_TOPIC, restaurantDecisionEvent);
    }
    public void decisionRejected(RestaurantDecisionEvent restaurantDecisionEvent){
        kafkaTemplate.send(RESTAURANT_REJECTED_TOPIC, restaurantDecisionEvent);
    }
}
