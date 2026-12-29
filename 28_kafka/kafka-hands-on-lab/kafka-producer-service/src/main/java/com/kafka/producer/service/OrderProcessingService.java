package com.kafka.producer.service;

import com.kafka.producer.entity.ProcessedEvent;
import com.kafka.producer.model.OrderEvent;
import com.kafka.producer.repository.ProcessedEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public class OrderProcessingService {
    private final ProcessedEventRepository processedEventRepository;

    @Transactional(transactionManager = "transactionManager")
    public boolean process(OrderEvent event) {

        if (processedEventRepository.existsById(event.eventId())) {
            return false;
        }

        // Perform your actual business operation here.

        processedEventRepository.save(new ProcessedEvent(event.eventId()));

        return true;
    }
}
