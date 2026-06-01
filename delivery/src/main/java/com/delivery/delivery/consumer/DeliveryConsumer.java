package com.delivery.delivery.consumer;

import com.delivery.delivery.dto.RestaurantEvent;
import com.delivery.delivery.model.Delivery;
import com.delivery.delivery.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DeliveryConsumer {
    @Autowired
    private DeliveryRepository deliveryRepository;

    private final String deliveryPartner = "John Doe";

    @KafkaListener(topics = "restaurant-confirmed", groupId = "delivery-service")
    public void deliveryConsumer(RestaurantEvent restaurantEvent){
        Delivery delivery = new Delivery();
        delivery.setOrderId(restaurantEvent.getOrderId());
        delivery.setRestaurantName(restaurantEvent.getRestaurantName());
        delivery.setDeliveryAddress(restaurantEvent.getDeliveryAddress());
        delivery.setCustomerName(restaurantEvent.getCustomerName());
        delivery.setDeliveryPartner(deliveryPartner);

        deliveryRepository.save(delivery);
    }
}
