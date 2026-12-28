package com.kafka.producer.service;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private static final String TOPIC = "orders-topic";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String key, String message) {
        kafkaTemplate.send(TOPIC, key, message);
        System.out.println("Message sent: " + message);
    }

    public void sendToSpecificPartition(String key, String message, int partition) {
        ProducerRecord<String, String> record = new ProducerRecord<>(
                TOPIC, partition, key, message
        );

        kafkaTemplate.send(record);

        System.out.println("Message sent to partition: " + partition);
    }
}
