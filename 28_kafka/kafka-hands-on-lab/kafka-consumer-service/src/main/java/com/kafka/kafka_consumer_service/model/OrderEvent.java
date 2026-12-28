package com.kafka.kafka_consumer_service.model;

public record OrderEvent(
        String orderId,
        String customerId,
        String product,
        double amount,
        String status
) {
}