package com.kafka.producer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic orderTopic() {
        return TopicBuilder.name("orders-topic")
                .partitions(3)
                .replicas(3)
                .build();
    }

    @Bean
    public NewTopic ordersProcessedTopic() {
        return TopicBuilder.name("orders-processed-topic")
                .partitions(3)
                .replicas(3)
                .build();
    }

    @Bean
    public NewTopic paymentsRequestedTopic() {
        return TopicBuilder.name("payments-requested-topic")
                .partitions(3)
                .replicas(3)
                .build();
    }
}
