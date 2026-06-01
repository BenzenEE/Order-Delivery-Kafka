package com.delivery.restaurant.consumer;

import com.delivery.restaurant.constant.RestaurantStatus;
import com.delivery.restaurant.dto.OrderCreatedEvent;
import com.delivery.restaurant.dto.RestaurantEvent;
import com.delivery.restaurant.entity.Restaurant;
import com.delivery.restaurant.producer.RestaurantProducer;
import com.delivery.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OrderConsumer {
    @Autowired
    private RestaurantRepository restaurantRepository;
    @Autowired
    private RestaurantProducer restaurantProducer;

    private static final Logger logger =
            LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(topics = "order-created", groupId = "restaurant-service")
    public void consumeOrderCreatedEvent(OrderCreatedEvent orderCreatedEvent){
        Random random = new Random();
        boolean isAccepted = random.nextBoolean();
        RestaurantStatus restaurantStatus = isAccepted ?
                RestaurantStatus.CONFIRMED : RestaurantStatus.REJECTED;

        Restaurant restaurant = new Restaurant();
        restaurant.setOrderId(orderCreatedEvent.getOrderId());
        restaurant.setRestaurantName(orderCreatedEvent.getRestaurantName());
        restaurant.setStatus(restaurantStatus.getStatus());
        restaurant.setAcceptedAt(LocalDateTime.now());

        restaurantRepository.save(restaurant);

        RestaurantEvent restaurantEvent = new RestaurantEvent(
                orderCreatedEvent.getOrderId(),
                orderCreatedEvent.getRestaurantName(),
                RestaurantStatus.READY.getStatus(),
                orderCreatedEvent.getCustomerName(),
                orderCreatedEvent.getDeliveryAddress(),
                LocalDateTime.now()
        );

        if (isAccepted){
            restaurantProducer.decisionConfirmed(restaurantEvent);
        }else{
            restaurantProducer.decisionRejected(restaurantEvent);
        }
        logger.info(
                "Restaurant decision for order {} : {}",
                orderCreatedEvent.getOrderId(),
                restaurantStatus.getStatus()
        );
    }
}
