package com.kafka.kafka_consumer_service.repository;

import com.kafka.kafka_consumer_service.entity.ProcessedOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessedOrderRepository extends JpaRepository<ProcessedOrder, String> {
    boolean existsByOrderId(String orderId);
}
