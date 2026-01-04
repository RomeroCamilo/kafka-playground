package com.example.kafka_demo.service;

import com.example.kafka_demo.model.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    @Value("${kafka.topic.name}")
    private String topicName;

    @Autowired
    private KafkaTemplate<String, Message> kafkaTemplate;

    public void sendMessage(Message message) {
        logger.info("Sending message to topic {}: {}", topicName, message);
        
        CompletableFuture<SendResult<String, Message>> future = 
            kafkaTemplate.send(topicName, message.getId(), message);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                logger.info("Message sent successfully: offset = {}", 
                    result.getRecordMetadata().offset());
            } else {
                logger.error("Failed to send message", ex);
            }
        });
    }
}