package com.example.billingservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BillingConsumer {

    private static final Logger log = LoggerFactory.getLogger(BillingConsumer.class);

    @KafkaListener(topics = "order-topic", groupId = "billing-service-group")
    public void consume(String orderEvent) {
        log.info("Billing Service - Received OrderCreated event: {}", orderEvent);
        log.info("Billing Service - Generating invoice for order: {}", orderEvent);
        // In a real application, parse the event and create an invoice in a database
    }
}
