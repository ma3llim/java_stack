package com.sameer.product_services.service;

import com.sameer.constants.KafkaTopics;
import com.sameer.core.ProductCreatedEvent;
import com.sameer.product_services.dto.CreateProduct;
import com.sameer.product_services.entity.Product;
import com.sameer.product_services.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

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

    public String createProduct(CreateProduct product) {
        String productId = UUID.randomUUID().toString();
        Product productdb = new Product(productId, product.title(), product.price(), product.quantity());
        Product savedProduct = productRepository.save(productdb);

        // Create Kafka event
        ProductCreatedEvent event = new ProductCreatedEvent(
                productId, product.title(), product.price(), product.quantity());

        // publish event to kafka
        try {
            SendResult<String, ProductCreatedEvent> result = kafkaTemplate
                    .send(KafkaTopics.PRODUCT_CREATED, productId, event).get();

            log.info("*** Result:  ***");
            log.info("Partition: {}", result.getRecordMetadata().partition());
            log.info("Topic: {}", result.getRecordMetadata().topic());
            log.info("Topic: {}", result.getRecordMetadata().offset());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }

        return savedProduct.getProductId();
    }
}
