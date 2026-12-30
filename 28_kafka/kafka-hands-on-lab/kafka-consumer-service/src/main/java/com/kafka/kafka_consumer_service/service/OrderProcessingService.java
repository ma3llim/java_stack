package com.kafka.kafka_consumer_service.service;

import com.kafka.kafka_consumer_service.entity.ProcessedOrder;
import com.kafka.kafka_consumer_service.repository.ProcessedOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderProcessingService {
    private final ProcessedOrderRepository repository;

    public OrderProcessingService(ProcessedOrderRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public boolean processOrder(String orderId) {
        if (repository.existsByOrderId(orderId)) {
            return false;
        }

        // Perform business processing here.
        repository.save(new ProcessedOrder(orderId, LocalDateTime.now()));

        return true;
    }
}
