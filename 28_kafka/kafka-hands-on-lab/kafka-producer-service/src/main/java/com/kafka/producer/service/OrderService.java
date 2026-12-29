package com.kafka.producer.service;

import com.kafka.producer.entity.Order;
import com.kafka.producer.entity.OutboxEvent;
import com.kafka.producer.model.OrderEvent;
import com.kafka.producer.repository.OrderRepository;
import com.kafka.producer.repository.OutboxEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    public OrderService(
            OrderRepository orderRepository,
            OutboxEventRepository outboxEventRepository,
            ObjectMapper objectMapper
    ) {
        this.orderRepository = orderRepository;
        this.outboxEventRepository = outboxEventRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional(transactionManager = "transactionManager")
    public void createOrder(OrderEvent event) {
        try {
            // 1. Save the actual Order
            Order order = new Order(
                    event.orderId(),
                    event.customerId(),
                    event.product(),
                    event.amount(),
                    event.status()
            );
            orderRepository.save(order);

            // 2. Convert event into JSON
            String payload = objectMapper.writeValueAsString(event);

            // 3. Save the event in the outbox table
            OutboxEvent outboxEvent = new OutboxEvent(event.orderId(), "OrderCreated", payload);

            outboxEventRepository.save(outboxEvent);
        } catch (JacksonException e) {
            throw new RuntimeException("Failed to serialize order event", e);
        }
    }
}
