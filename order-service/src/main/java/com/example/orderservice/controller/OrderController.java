package com.example.orderservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);
    private static final String TOPIC = "order-topic";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public String createOrder(@RequestBody String order) {
        log.info("Received order: {}", order);
        kafkaTemplate.send(TOPIC, order);
        log.info("Published OrderCreated event to topic '{}'", TOPIC);
        return "Order Created & Event Published";
    }

    @GetMapping("/health")
    public String health() {
        return "Order Service is UP";
    }
}
