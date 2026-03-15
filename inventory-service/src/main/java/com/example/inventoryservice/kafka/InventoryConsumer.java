package com.example.inventoryservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    private static final Logger log = LoggerFactory.getLogger(InventoryConsumer.class);

    @KafkaListener(topics = "order-topic", groupId = "inventory-service-group")
    public void consume(String orderEvent) {
        log.info("Inventory Service - Received OrderCreated event: {}", orderEvent);
        log.info("Inventory Service - Updating stock for order: {}", orderEvent);
        // In a real application, parse the event and update stock in a database
    }
}
