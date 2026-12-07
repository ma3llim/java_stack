package com.sameer.email_services.handler;

import com.sameer.constants.KafkaTopics;
import com.sameer.core.ProductCreatedEvent;
import com.sameer.email_services.exception.NotRetryableException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@KafkaListener(topics = KafkaTopics.PRODUCT_CREATED)
public class ProductCreatedEventHandler {

    @KafkaHandler
    public void handle(ProductCreatedEvent productCreatedEvent) {
        log.info("Received a new Event: {}", productCreatedEvent);

        throw new NotRetryableException(
                "Testing non-retryable exception"
        );

    }
}
