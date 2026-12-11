package com.sameer.product_services.service;

import com.sameer.constants.KafkaTopics;
import com.sameer.core.ProductCreatedEvent;
import com.sameer.product_services.dto.CreateProduct;
import com.sameer.product_services.entity.Product;
import com.sameer.product_services.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

@Service
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;
    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;

    public ProductService(ProductRepository productRepository, KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
        this.productRepository = productRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public String createProduct(CreateProduct createProduct) {
        String productId = UUID.randomUUID().toString();
        String messageId = UUID.randomUUID().toString();

        Product product = new Product(productId, createProduct.title(), createProduct.price(), createProduct.quantity());
        Product savedProduct = productRepository.save(product);

        // Create Kafka event
        ProductCreatedEvent event = new ProductCreatedEvent(
                productId,
                createProduct.title(),
                createProduct.price(),
                createProduct.quantity()
        );

        // publish event to kafka
        try {
            ProducerRecord<String, ProductCreatedEvent> record = new ProducerRecord<>(
                    KafkaTopics.PRODUCT_CREATED,
                    productId,
                    event
            );

            record.headers().add("messageId", messageId.getBytes(StandardCharsets.UTF_8));

            SendResult<String, ProductCreatedEvent> result = kafkaTemplate
                    .send(record).get();

            log.info("*** Result:  ***");
            log.info("Message ID: {}", messageId);
            log.info("Partition: {}", result.getRecordMetadata().partition());
            log.info("Topic: {}", result.getRecordMetadata().topic());
            log.info("Offset: {}", result.getRecordMetadata().offset());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Kafka publishing interrupted", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Failed to publish Kafka event", e);
        }

        return savedProduct.getProductId();
    }
}
