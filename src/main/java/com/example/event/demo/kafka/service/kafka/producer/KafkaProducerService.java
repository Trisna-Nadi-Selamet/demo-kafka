package com.example.event.demo.kafka.service.kafka.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate kafkaTemplate;

    @Value("${kafka.topic.user.name}")
    private String usersTopic;

    public KafkaProducerService(KafkaTemplate kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendUsersCreated(String message) {
        kafkaTemplate.send(usersTopic, message);

    }

    public void updatedUsers(String message) {
        kafkaTemplate.send(usersTopic, message);
    }
}
