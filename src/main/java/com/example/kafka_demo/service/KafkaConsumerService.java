package com.example.kafka_demo.service;

import com.example.kafka_demo.model.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    @Autowired
    private MessageStore messageStore;

    @KafkaListener(topics = "${kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeMessage(Message message) {
        logger.info("Received and deserialized message: {}", message);
        logger.info("Message ID: {}", message.getId());
        logger.info("Message Content: {}", message.getContent());
        logger.info("Message Timestamp: {}", message.getTimestamp());
        
        // Store the message
        messageStore.addMessage(message);
        
        // Add your business logic here
        processMessage(message);
    }

    private void processMessage(Message message) {
        // Your processing logic goes here
        logger.info("Processing message with ID: {}", message.getId());
    }
}