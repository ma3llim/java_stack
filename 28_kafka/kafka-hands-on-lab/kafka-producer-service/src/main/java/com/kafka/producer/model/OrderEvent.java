package com.kafka.producer.model;

public record OrderEvent(
        String eventId,
        String orderId,
        String customerId,
        String product,
        double amount,
        String status
) {
}
