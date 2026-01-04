package com.example.kafka_demo.controller;

import com.example.kafka_demo.model.Message;
import com.example.kafka_demo.service.KafkaProducerService;
import com.example.kafka_demo.service.MessageStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private KafkaProducerService producerService;

    @Autowired
    private MessageStore messageStore;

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