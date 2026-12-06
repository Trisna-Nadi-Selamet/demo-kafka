package com.example.event.demo.kafka.service.kafka.consumer;

import org.springframework.stereotype.Service;

import lombok.extern.log4j.Log4j2;

import org.springframework.kafka.annotation.KafkaListener;

@Service
@Log4j2
public class KafkaConsumerService {

    @KafkaListener(topics = "${kafka.topic.user.name}", groupId = "${spring.kafka.consumer.group-id}")

    public void consumeUserCreated(String message) {

        log.info("================================");
        log.info("KAFKA USER CREATED EVENT");
        log.info("Message : " + message);
        log.info("================================");
    }
}
