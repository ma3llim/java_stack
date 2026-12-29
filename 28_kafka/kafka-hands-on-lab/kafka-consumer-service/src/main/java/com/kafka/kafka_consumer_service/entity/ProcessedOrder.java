package com.kafka.kafka_consumer_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "processed_orders")
public class ProcessedOrder {
    @Id
    @Column(name = "order_id", nullable = false)
    private String orderId;

    @Column(name = "processed_at", nullable = false)
    private LocalDateTime processedAt;
}