package com.example.kafka_demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import com.mongodb.client.MongoClient;

@Configuration
public class MongoConnetionDebug {

  @Bean
  CommandLineRunner printMongoConnection(
      MongoTemplate mongoTemplate,
      MongoClient mongoClient
  ) {
    return args -> {
      System.out.println(">>> Mongo DB in use      : " + mongoTemplate.getDb().getName());
      System.out.println(">>> Mongo Client         : " + mongoClient);
      System.out.println(">>> Mongo Collection     : " +
          mongoTemplate.getCollection("kafkaHist").getNamespace());
    };
  }
}
