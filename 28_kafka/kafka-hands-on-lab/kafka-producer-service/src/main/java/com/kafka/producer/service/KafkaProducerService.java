package com.kafka.producer.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class KafkaProducerService {
    private static final String TOPIC = "orders-topic";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendToSpecificPartition(String key, String message, int partition) {
        ProducerRecord<String, String> record = new ProducerRecord<>(
                TOPIC, partition, key, message
        );

        kafkaTemplate.send(record);

        log.info("Message sent to partition: {}", partition);
    }

    public CompletableFuture<SendResult<String, String>> sendMessage(String key, String message) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(TOPIC, key, message);

        future.whenComplete((result, exception) -> {
            if (exception == null) {
                log.info("Message sent successfully!");
                log.info("Topic: {}", result.getRecordMetadata().topic());
                log.info("Partition: {}", result.getRecordMetadata().partition());
                log.info("Offset: {}", result.getRecordMetadata().offset());
            } else {
                log.warn("Message publishing failed: {}", exception.getMessage());
            }
        });

        return future;
    }
}
