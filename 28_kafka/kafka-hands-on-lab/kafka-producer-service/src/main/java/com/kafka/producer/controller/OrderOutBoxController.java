package com.kafka.producer.controller;

import com.kafka.producer.model.OrderEvent;
import com.kafka.producer.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/outbox/orders")
public class OrderOutBoxController {
    private final OrderService orderService;

    public OrderOutBoxController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderEvent event) {
        orderService.createOrder(event);

        return ResponseEntity.ok("Order and outbox event saved successfully");
    }
}
