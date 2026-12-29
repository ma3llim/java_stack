package com.kafka.producer.service;

import com.kafka.producer.model.OrderEvent;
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
    private final KafkaTemplate<String, Object> kafkaTemplateWithObject;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate, KafkaTemplate<String, Object> kafkaTemplateWithObject) {
        this.kafkaTemplate = kafkaTemplate;
        this.kafkaTemplateWithObject = kafkaTemplateWithObject;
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

        return future.whenComplete((result, exception) -> {
            if (exception == null) {
                log.info(
                        "Message successfully published. Topic: {}, Partition: {}, Offset: {}",
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()
                );
            } else {
                log.error("Kafka message publishing failed. Key: {}", key, exception);
            }
        });
    }

    public void sendOrderEvent(OrderEvent orderEvent) {
        kafkaTemplateWithObject.send(TOPIC, orderEvent.orderId(), orderEvent);
    }

    public void publishOrderEvents(OrderEvent event) {
        kafkaTemplateWithObject.executeInTransaction(operations -> {
            try {
                operations.send(
                        "orders-processed-topic",
                        event.orderId(),
                        event
                ).get();

                operations.send(
                        "payments-requested-topic",
                        event.orderId(),
                        event
                ).get();

                log.info(
                        "Both events published inside Kafka transaction for order: {}",
                        event.orderId()
                );

                return true;
            } catch (Exception exception) {
                throw new RuntimeException("Kafka transaction failed", exception);
            }
        });
    }
}
