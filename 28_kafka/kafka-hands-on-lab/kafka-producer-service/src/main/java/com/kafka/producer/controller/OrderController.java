package com.kafka.producer.controller;

import com.kafka.producer.model.OrderEvent;
import com.kafka.producer.service.KafkaProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final KafkaProducerService producerService;

    public OrderController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String createOrder(@RequestParam String orderId, @RequestBody String order) {
        producerService.sendMessage(orderId, order);

        return "Order publishing initiated!";
    }


    @PostMapping("/partition")
    public String sendToPartition(@RequestParam String orderId, @RequestParam int partition, @RequestBody String order) {
        producerService.sendToSpecificPartition(orderId, order, partition);

        return "Message sent to partition " + partition;
    }

    @PostMapping("/batch-test")
    public String batchTest() {
        for (int i = 1; i <= 100; i++) {
            producerService.sendMessage("BATCH-" + i, "Test message " + i);
        }

        return "100 messages submitted!";
    }

    @PostMapping("/json")
    public String createJsonOrder(@RequestBody OrderEvent orderEvent) {
        producerService.sendOrderEvent(orderEvent);

        return "JSON order event publishing initiated!";
    }

    @PostMapping("/transaction")
    public ResponseEntity<String> publishTransaction(@RequestBody OrderEvent event) {
        producerService.publishOrderEvents(event);

        return ResponseEntity.ok("Transactional events published successfully");
    }
}
