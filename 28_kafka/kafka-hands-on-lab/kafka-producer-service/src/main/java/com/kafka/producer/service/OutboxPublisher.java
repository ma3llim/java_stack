package com.kafka.producer.service;

import com.kafka.producer.entity.OutboxEvent;
import com.kafka.producer.model.OrderEvent;
import com.kafka.producer.repository.OutboxEventRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.ExecutionException;

@Slf4j
@Service
public class OutboxPublisher {

    private final OutboxEventRepository outboxRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OutboxPublisher(
            OutboxEventRepository outboxRepository,
            KafkaTemplate<String, Object> kafkaTemplate,
            ObjectMapper objectMapper
    ) {
        this.outboxRepository = outboxRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Scheduled(fixedDelay = 5000)
    public void publishPendingEvents() {

        var pendingEvents =
                outboxRepository.findByStatusOrderByCreatedAtAsc("PENDING");

        for (OutboxEvent event : pendingEvents) {
            try {
                OrderEvent orderEvent = objectMapper.readValue(
                        event.getPayload(),
                        OrderEvent.class
                );

                kafkaTemplate.executeInTransaction(operations -> {
                    try {
                        operations.send(
                                "orders-topic",
                                event.getAggregateId(),
                                orderEvent
                        ).get();

                        return true;

                    } catch (InterruptedException exception) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException(exception);

                    } catch (ExecutionException exception) {
                        throw new RuntimeException(exception);
                    }
                });

                markAsPublished(event);

                log.info(
                        "Outbox event published successfully. Event ID: {}",
                        event.getId()
                );

            } catch (Exception exception) {
                log.error(
                        "Failed to publish outbox event: {}",
                        event.getId(),
                        exception
                );
            }
        }
    }

    @Transactional(transactionManager = "transactionManager")
    public void markAsPublished(OutboxEvent event) {
        event.markAsPublished();
        outboxRepository.save(event);
    }
}