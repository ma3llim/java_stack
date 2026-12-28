package com.kafka.kafka_consumer_service.listener;

import com.kafka.kafka_consumer_service.model.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderEventListener {
    @KafkaListener(topics = "orders-topic", groupId = "order-consumer-group")
    public void consume(OrderEvent orderEvent) {
        log.info("Order event received! Order ID: {}, Customer ID: {}, Product: {}, Amount: {}, Status: {}",
                orderEvent.orderId(),
                orderEvent.customerId(),
                orderEvent.product(),
                orderEvent.amount(),
                orderEvent.status());
    }
}
