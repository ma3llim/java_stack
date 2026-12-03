package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.dto.CreateProduct;
import org.example.entity.Product;
import org.example.repository.ProductRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;
    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;

    public ProductService(ProductRepository productRepository, KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
        this.productRepository = productRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public String createProduct(CreateProduct product) {
        String productId = UUID.randomUUID().toString();
        Product productdb = new Product(productId, product.title(), product.price(), product.quantity());
        Product savedProduct = productRepository.save(productdb);

        // Create Kafka event
        ProductCreatedEvent event = new ProductCreatedEvent(
                productId, product.title(), product.price(), product.quantity());

        // publish event to kafka
        CompletableFuture<SendResult<String, ProductCreatedEvent>> future = kafkaTemplate.send("product-created-events-topic", productId, event);

        future.whenComplete((result, exception) -> {
            if (exception == null) {
                log.info("Message sent successfully!");
                log.info("Topic: {}", result.getRecordMetadata().topic());
                log.info("Partition: {}", result.getRecordMetadata().partition());
                log.info("Offset: {}", result.getRecordMetadata().offset());
            } else {
                log.error("Failed to send message", exception);
            }
        });
        log.info("********** Returning Product Id");
        future.join();
        return savedProduct.getProductId();
    }
}
