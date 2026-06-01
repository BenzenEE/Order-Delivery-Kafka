package com.delivery.restaurant.producer;

import com.delivery.restaurant.dto.RestaurantEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RestaurantProducer {
    @Autowired
    private KafkaTemplate<String, RestaurantEvent> kafkaTemplate;
    private final String RESTAURANT_CONFIRMED_TOPIC = "restaurant-confirmed";
    private final String RESTAURANT_REJECTED_TOPIC = "restaurant-rejected";
    public void decisionConfirmed(RestaurantEvent restaurantEvent){
        kafkaTemplate.send(RESTAURANT_CONFIRMED_TOPIC, restaurantEvent);
    }
    public void decisionRejected(RestaurantEvent restaurantEvent){
        kafkaTemplate.send(RESTAURANT_REJECTED_TOPIC, restaurantEvent);
    }
}
