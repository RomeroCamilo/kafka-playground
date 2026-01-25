# Read Me First
The following was discovered as part of building this project:

* The original package name 'com.example.kafka-demo' is invalid and this project uses 'com.example.kafka_demo' instead.

# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.0.1/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.0.1/maven-plugin/build-image.html)
* [Spring Web](https://docs.spring.io/spring-boot/4.0.1/reference/web/servlet.html)
* [Apache Kafka Streams Support](https://docs.spring.io/spring-kafka/reference/streams.html)
* [Apache Kafka Streams Binding Capabilities of Spring Cloud Stream](https://docs.spring.io/spring-cloud-stream/reference/kafka/kafka-streams-binder/usage.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Samples for using Apache Kafka Streams with Spring Cloud stream](https://github.com/spring-cloud/spring-cloud-stream-samples/tree/main/kafka-streams-samples)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.





### How to start app:

Download docker for macbook

Do the following commands:

docker compose up -d 

mvn spring-boot:run

App should be running.

CURLS:
curl http://localhost:8080/api/messages/health

curl -X POST http://localhost:8080/api/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"content": "Hello Kafka!"}'


curl -X POST http://localhost:8080/api/messages/publish \
-H "Content-Type: application/json" \
-d '{
"id": "msg-001",
"content": "Hello from Kafka!",
"timestamp": 1704326400000
}'


curl -X POST http://localhost:8080/api/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"content": "First message"}'

curl -X POST http://localhost:8080/api/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"content": "Second message"}'

curl -X POST http://localhost:8080/api/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"content": "Third message"}'


curl http://localhost:8080/api/messages/consumed


curl -X DELETE http://localhost:8080/api/messages/consumed


# 1. Check health
curl http://localhost:8080/api/messages/health

# 2. Publish some messages
curl -X POST http://localhost:8080/api/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"content": "Test message 1"}'

curl -X POST http://localhost:8080/api/messages/publish \
  -H "Content-Type: application/json" \
  -d '{"content": "Test message 2"}'

# 3. View consumed messages
curl http://localhost:8080/api/messages/consumed

# 4. Clear messages
curl -X DELETE http://localhost:8080/api/messages/consumed




# How security works:
1. Request arrives with header: "Authorization: Basic YWRtaW46YWRtaW4xMjM="

2. .httpBasic(withDefaults()) intercepts it

3. Spring decodes Base64 → "admin:admin123"

4. Spring calls: userDetailsService.loadUserByUsername("admin")
   ↑ THIS IS WHEN IT'S USED

5. Spring compares:
   - Provided password: "admin123"
   - Stored password: BCrypt hash from UserDetails

6. If match → SecurityContext is populated, request continues
   If no match → 401 Unauthorized




