package com.sameer.email_services.handler;

import com.sameer.constants.KafkaTopics;
import com.sameer.core.ProductCreatedEvent;
import com.sameer.email_services.entity.ProcessedEvent;
import com.sameer.email_services.exception.NotRetryableException;
import com.sameer.email_services.repository.ProcessedEventRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Slf4j
@KafkaListener(topics = KafkaTopics.PRODUCT_CREATED)
public class ProductCreatedEventHandler {
    private final ProcessedEventRepository processedEventRepository;

    public ProductCreatedEventHandler(ProcessedEventRepository processedEventRepository) {
        this.processedEventRepository = processedEventRepository;
    }

    @KafkaHandler
    @Transactional
    public void handle(
            @Payload ProductCreatedEvent productCreatedEvent,
            @Header("messageId") String messageId,
            @Header(KafkaHeaders.RECEIVED_KEY) String messageKey) {

        // check if this message was already processed before
        if (processedEventRepository.existsByMessageId(messageId)) {
            log.info("Found a Duplicate messageId: {}", messageId);
        }

        log.info("Received a new Event: {} | Message ID: {} | Product Key: {}",
                productCreatedEvent, messageId, messageKey);

        // Saving a unique messageId in a database table
        try {
            processedEventRepository.save(ProcessedEvent.builder()
                    .productId(productCreatedEvent.productId())
                    .messageId(messageId)
                    .build()
            );
        } catch (DataIntegrityViolationException exception) {
            throw new NotRetryableException(exception.getMessage());
        }

    }
}
