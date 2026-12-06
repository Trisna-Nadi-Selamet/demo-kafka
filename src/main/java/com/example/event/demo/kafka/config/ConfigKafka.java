package com.example.event.demo.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class ConfigKafka {

    @Value("${kafka.topic.user.name}")
    private String userTopic;

    @Value("${kafka.topic.user.partitions}")
    private int userPartition;

    @Value("${kafka.topic.user.replicas}")
    private int userReplicas;

    @Bean
    public NewTopic userTopic() {
        return TopicBuilder.name(userTopic)
                .partitions(userPartition)
                .replicas(userReplicas)
                .build();
    }

}
