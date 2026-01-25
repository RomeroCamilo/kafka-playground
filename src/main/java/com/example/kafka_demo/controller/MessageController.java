package com.example.kafka_demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafka_demo.model.Message;
import com.example.kafka_demo.repository.MessageRepository;
import com.example.kafka_demo.service.KafkaProducerService;
import com.example.kafka_demo.service.MessageStore;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private KafkaProducerService producerService;

    @Autowired
    private MessageStore messageStore;

    @Autowired
    private MessageRepository messageRepository;

    @PostMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestBody Message message) {
        // Generate ID if not provided
        if (message.getId() == null || message.getId().isEmpty()) {
            message.setId(UUID.randomUUID().toString());
        }
        
        // Set timestamp if not provided or is null
        if (message.getTimestamp() == null || message.getTimestamp() == 0) {
            message.setTimestamp(System.currentTimeMillis());
        }

        producerService.sendMessage(message);
        try {
            Message saved = messageRepository.save(message);
            System.out.println("MongoDB save result: " + saved);
        } catch (Exception e) {
            System.out.println("MongoDB save FAILED: " + e.getMessage());
            e.printStackTrace();
        }
        return new ResponseEntity<>("Message published successfully: " + message.getId(), 
            HttpStatus.OK);
    }

    @GetMapping("/consumed")
    public ResponseEntity<List<Message>> getConsumedMessages() {
        return ResponseEntity.ok(messageStore.getAllMessages());
    }

    @DeleteMapping("/consumed")
    public ResponseEntity<String> clearConsumedMessages() {
        messageStore.clear();
        return ResponseEntity.ok("All consumed messages cleared");
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Kafka service is running");
    }
}