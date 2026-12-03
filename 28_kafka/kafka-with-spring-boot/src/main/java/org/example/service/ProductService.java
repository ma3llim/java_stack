package org.example.service;

import org.example.dto.CreateProduct;
import org.example.entity.Product;
import org.example.repository.ProductRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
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
        kafkaTemplate.send("product-created-events-topic", productId, event);
        
        return savedProduct.getProductId();
    }
}
