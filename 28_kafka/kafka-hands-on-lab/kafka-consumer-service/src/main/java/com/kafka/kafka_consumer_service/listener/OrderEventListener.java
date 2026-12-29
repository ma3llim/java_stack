package com.kafka.kafka_consumer_service.listener;

import com.kafka.kafka_consumer_service.model.OrderEvent;
import com.kafka.kafka_consumer_service.service.OrderProcessingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderEventListener {
    private final OrderProcessingService orderProcessingService;

    public OrderEventListener(OrderProcessingService orderProcessingService) {
        this.orderProcessingService = orderProcessingService;
    }

    @KafkaListener(topics = "orders-topic", groupId = "order-consumer-group")
    public void consume(OrderEvent event, Acknowledgment acknowledgment) {
        log.info("Processing order: {}", event.orderId());

        boolean processed = orderProcessingService.processOrder(event.orderId());

        if (!processed) {
            log.info("Duplicate order detected: {}", event.orderId());
        } else {
            log.info("Successfully processed order: {}", event.orderId());
        }

        if (event.orderId().equals("ORD-9999")) {
            log.error("Simulating consumer crash before acknowledgment!");
            throw new RuntimeException("Simulated processing failure");
        }

        // Business processing happens here
        acknowledgment.acknowledge();

        log.info("Offset acknowledged for order: {}", event.orderId());
    }
}
