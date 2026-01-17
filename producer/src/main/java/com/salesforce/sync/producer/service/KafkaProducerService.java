package com.salesforce.sync.producer.service;

import com.salesforce.sync.producer.model.Contact;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);
    
    private final KafkaTemplate<String, Contact> kafkaTemplate;
    private final String topicName;

    public KafkaProducerService(KafkaTemplate<String, Contact> kafkaTemplate, 
                                @Value("${app.kafka.topic}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public void send(Contact contact) {
        logger.info("Sending contact ID {} to Kafka topic: {}", contact.getId(), topicName);
        
        // Key = Contact ID (Ensures ordering for specific updates)
        // Value = The Contact object itself
        kafkaTemplate.send(topicName, contact.getId(), contact);
    }
}