package com.example.event.demo.kafka.service.kafka.listener;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.event.demo.kafka.service.kafka.producer.KafkaProducerService;

@Component
public class KafkaEventListener {

    private final KafkaProducerService kafkaProducerService;
    private final ObjectMapper objectMapper;

    public KafkaEventListener(KafkaProducerService kafkaProducerService, ObjectMapper objectMapper) {

        this.kafkaProducerService = kafkaProducerService;
        this.objectMapper = objectMapper;
    }

}
